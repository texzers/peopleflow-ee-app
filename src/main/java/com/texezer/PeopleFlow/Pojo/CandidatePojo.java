package com.texezer.PeopleFlow.Pojo;

import com.texezer.PeopleFlow.Entity.Address;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class CandidatePojo {


    @NotBlank
    private String name;

    @Email
    @NotBlank
    private String email;

    @Size(max = 12)
    private String phone;


    private String gender;

    private AddressPojo addressPojo;

    private List<RolePojo> role;

    private Set<CompanyPojo> company = new HashSet<>();

    public CandidatePojo() {
    }


    public CandidatePojo(String name, String email, String phone, String gender, AddressPojo addressPojo, List<RolePojo> role, Set<CompanyPojo> company) {
        this.name = name;
        this.email = email;
        this.phone = phone;
        this.gender = gender;
        this.addressPojo = addressPojo;
        this.role = role;
        this.company = company;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public String getGender() {
        return gender;
    }

    public void setGender(String gender) {
        this.gender = gender;
    }

    public AddressPojo getAddressPojo() {
        return addressPojo;
    }

    public void setAddressPojo(AddressPojo addressPojo) {
        this.addressPojo = addressPojo;
    }

    public List<RolePojo> getRole() {
        return role;
    }

    public void setRole(List<RolePojo> role) {
        this.role = role;
    }

    public Set<CompanyPojo> getCompany() {
        return company;
    }

    public void setCompany(Set<CompanyPojo> company) {
        this.company = company;
    }
}
