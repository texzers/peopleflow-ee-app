package com.texezer.PeopleFlow.Services;

import com.texezer.PeopleFlow.Entity.*;
import com.texezer.PeopleFlow.ExceptionClasses.UserAlreadyExist;
import com.texezer.PeopleFlow.ExceptionClasses.UserNotFoundException;
import com.texezer.PeopleFlow.HelperClass.ExcelWriter;
import com.texezer.PeopleFlow.HelperClass.ReadFile;
import com.texezer.PeopleFlow.PeopleDto.CandidateDto;
import com.texezer.PeopleFlow.Pojo.*;
import com.texezer.PeopleFlow.Repo.CandidateRepo;
import com.texezer.PeopleFlow.Repo.CompanyRepo;
import com.texezer.PeopleFlow.Repo.UsersRepo;

import jakarta.servlet.http.HttpServletResponse;
import jakarta.validation.Valid;
import org.jspecify.annotations.Nullable;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.CachePut;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.client.RestTemplate;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.*;
import java.util.stream.Collectors;

@Service
public class CandidateService {

    @Autowired
    private ReadFile readFile;

    @Autowired
    private CompanyRepo companyRepository;

    @Autowired
    private CandidateRepo candidateRepo;

    @Autowired
    private ExcelWriter excelWriter;

    @Autowired
    private UsersRepo usersRepo;

    @Autowired
    private AuditService auditService;

    private static Logger logger = LoggerFactory.getLogger(CandidateService.class);

    private CandidateDto setIntoCandidate(Candidate candidate){
        CandidateDto candidateDto = new CandidateDto();
        candidate.setId(candidate.getId());
        candidateDto.setName(candidate.getName());
        candidateDto.setEmail(candidate.getEmail());
        candidateDto.setPhone(candidate.getPhone());
        candidateDto.setGender(candidate.getGender());
        AddressPojo addressPojo = new AddressPojo(
                candidate.getAddress().getDoorNumber(),
                candidate.getAddress().getStreet(),
                candidate.getAddress().getArea(),
                candidate.getAddress().getDistrict(),
                candidate.getAddress().getPinCode());
        candidateDto.setAddressPojo(addressPojo);

        List<RolePojo> rolePojo = candidate.getRole().stream()
                        .map(e -> {
                            RolePojo pojo = new RolePojo();
                            pojo.setDestination(e.getDestination());
                            return pojo;
                        }).toList();
        candidateDto.setRole(rolePojo);
        Set<CompanyPojo> companyPojo = candidate.getCompany()
                                .stream()
                                .map(e -> {
                                    CompanyPojo  companyPojo1  = new CompanyPojo();
                                    companyPojo1.setCompanyName(e.getCompanyName());
                                    companyPojo1.setCompanyAddress(e.getCompanyAddress());
                                    return companyPojo1;
                                }).collect(Collectors.toSet());
        candidateDto.setCompany(companyPojo);
       return candidateDto;
    }

    private Candidate setCandidate(CandidatePojo candidatePojo){
        Candidate candidate = new Candidate();

        candidate.setName(candidatePojo.getName());
        candidate.setEmail(candidatePojo.getEmail());
        candidate.setPhone(candidate.getPhone());
        candidate.setGender(candidatePojo.getGender());
        Address address = new Address();
        address.setDoorNumber(candidatePojo.getAddressPojo().getDoorNumber());
        address.setStreet(candidatePojo.getAddressPojo().getStreet());
        address.setArea(candidatePojo.getAddressPojo().getArea());
        address.setDistrict(candidatePojo.getAddressPojo().getDistrict());
        address.setPinCode(candidatePojo.getAddressPojo().getPinCode());
        candidate.setAddress(address);
        List<Role>  roles =  candidatePojo.getRole()
                             .stream()
                                     .map(e ->
                                     {
                                         Role role = new Role();
                                         role.setDestination(e.getDestination());
                                         role.setCandidate(candidate);
                                         return role;
                                     }).toList();
        candidate.setRole(roles);
        Set<Company>   companies = candidatePojo.getCompany().stream()
                .map(e -> {
                    Company company = new Company();
                    company.setCompanyName(e.getCompanyName());
                    company.setCompanyAddress(e.getCompanyAddress());
                    return company;
                }).collect(Collectors.toSet());
        candidate.setCompany(companies);
        return  candidate;

    }


    @Cacheable(value = "candidate", key = "#id.toString()", unless = "#result == null")
    public CandidateDto getCandidateById(Integer id) {

        return candidateRepo.findById(id)
                .map(this::setIntoCandidate)
                .orElse(null);
    }

    @Transactional
    public String uploadCandidates(MultipartFile file) throws IOException {
        List<CandidatePojo> pojos = readFile.readExcel(file.getInputStream());
        Set<String> processedEmails = new HashSet<>();

        for (CandidatePojo pojo : pojos) {

            if (pojo.getEmail() == null || !processedEmails.add(pojo.getEmail())) {
                continue;
            }

            Candidate candidate = candidateRepo
                    .findByEmail(pojo.getEmail())
                    .orElseGet(Candidate::new);

            candidate.setEmail(pojo.getEmail());
            candidate.setName(pojo.getName());
            candidate.setPhone(pojo.getPhone());
            candidate.setGender(pojo.getGender());
            if (pojo.getAddressPojo() != null) {
                Address address = candidate.getAddress() != null
                        ? candidate.getAddress()
                        : new Address();

                address.setDoorNumber(pojo.getAddressPojo().getDoorNumber());
                address.setStreet(pojo.getAddressPojo().getStreet());
                address.setArea(pojo.getAddressPojo().getArea());
                address.setDistrict(pojo.getAddressPojo().getDistrict());
                address.setPinCode(pojo.getAddressPojo().getPinCode());

                candidate.setAddress(address);
            }

            if (candidate.getRole() == null) {
                candidate.setRole(new ArrayList<>());
            } else {
                candidate.getRole().clear();
            }

            if (pojo.getRole() != null) {
                for (RolePojo r : pojo.getRole()) {
                    Role role = new Role();
                    role.setDestination(r.getDestination());
                    role.setCandidate(candidate);
                    candidate.getRole().add(role);
                }
            }

            Set<Company> companies = new HashSet<>();

            if (pojo.getCompany() != null) {
                for (CompanyPojo cp : pojo.getCompany()) {
                    Company company = companyRepository
                            .findByCompanyName(cp.getCompanyName())
                            .orElseGet(() -> {
                                Company newCompany = new Company();
                                newCompany.setCompanyName(cp.getCompanyName());
                                newCompany.setCompanyAddress(cp.getCompanyAddress());
                                return companyRepository.save(newCompany);
                            });
                    companies.add(company);
                }
            }

            candidate.setCompany(companies);
            candidateRepo.save(candidate);
        }
        return "Data uploaded and updated successfully";
    }

    public void downloadExcel(HttpServletResponse response) throws IOException {

        List<Candidate> candidates = candidateRepo.findAll();

        List<Map<String, String>> data = candidates.stream()
                .map(c -> Map.of(
                        "Name", c.getName(),
                        "Email", c.getEmail(),
                        "Phone", c.getPhone(),
                        "Gender", c.getGender(),
                        "Address", c.getAddress() != null
                                ? String.format("%s, %s, %s, %s, %s",
                                c.getAddress().getDoorNumber(),
                                c.getAddress().getStreet(),
                                c.getAddress().getArea(),
                                c.getAddress().getDistrict(),
                                c.getAddress().getPinCode()
                        ) : "",
                        "Roles", c.getRole() != null
                                ? c.getRole().stream()
                                .map(Role::getDestination)
                                .collect(Collectors.joining(", "))
                                : "",
                        "Companies", c.getCompany() != null
                                ? c.getCompany().stream()
                                .map(Company::getCompanyName)
                                .collect(Collectors.joining(", "))
                                : ""
                ))
                .toList();


        excelWriter.writeToExcel(data, response);
    }

    @Transactional
    @CacheEvict(value = "candidate", allEntries = true)
    public String deleteByEmail(String email){
        Optional<Candidate> byEmail = candidateRepo.findByEmail(email);
        if(byEmail.isPresent()) {
            candidateRepo.deleteByEmail(email.trim());
            logger.info("user successfully deleted");
            auditService.log("candidate",byEmail.get().getId(), "deleted user");
            return "User is deleted";
        }
        logger.error("while deleting found user not found in db");
        throw new UserNotFoundException("user not found in our db");

    }

    @CachePut(value = "candidate", key = "#result.id.toString()")
    public CandidateDto updateUserInfo(CandidatePojo candidatePojo) {
        Optional<Candidate> candidate = candidateRepo.findByEmail(candidatePojo.getEmail());
        if (candidate.isPresent()) {
            Candidate setCandidate = setCandidate(candidatePojo);
            Candidate candidate1 = candidateRepo.save(setCandidate);
            auditService.log("candidate",candidate1.getId(), "updated the user info");
            return setIntoCandidate(candidate1);
        }
        logger.error("user not found");
        throw new UserNotFoundException("User not found");
    }

    public CandidateDto CreateNewUser(@Valid CandidatePojo candidatePojo) {
        Optional<Candidate> candidate = candidateRepo.findByEmail(candidatePojo.getEmail());
        if (!candidate.isEmpty()) {
            Candidate setCandidate = setCandidate(candidatePojo);
            Candidate candidate1 = candidateRepo.save(setCandidate);
            auditService.log("candidate",candidate1.getId(), "created new user");
            logger.info("user is created");
            return setIntoCandidate(candidate1);
        }
        logger.error("user already exist");
        throw new UserAlreadyExist("User already exist");
    }

    public ResponseEntity<?> getJoke() {
        RestTemplate restTemplate = new RestTemplate();
        String url = "https://randomuser.me/api/";
        return ResponseEntity.ok(restTemplate.getForObject(url, Object.class));
    }

}
