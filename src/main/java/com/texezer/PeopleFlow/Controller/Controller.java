package com.texezer.PeopleFlow.Controller;

import com.texezer.PeopleFlow.PeopleDto.CandidateDto;
import com.texezer.PeopleFlow.Pojo.CandidatePojo;
import com.texezer.PeopleFlow.Pojo.FilePojo;
import com.texezer.PeopleFlow.Pojo.UsersPojo;
import com.texezer.PeopleFlow.Services.CandidateService;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.validation.Valid;
import org.springdoc.core.service.SecurityService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/1.0")
public class Controller {
    @Autowired
    private CandidateService candidateService;

    private SecurityService securityService;


    @GetMapping("/getById")
    public ResponseEntity<?> getUsersByID(@RequestParam("id") Integer id){
        return ResponseEntity.ok(candidateService.getCandidateById(id));
    }

    @PostMapping(value = "/upload", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    public ResponseEntity<String> uploadCandidates(
            @RequestParam("file") MultipartFile file) {

        if (file.isEmpty()) {
            return ResponseEntity.badRequest().body("File is empty");
        }

        if (!file.getOriginalFilename().endsWith(".xlsx")) {
            return ResponseEntity.badRequest().body("Only .xlsx files are allowed");
        }

        try {
            return ResponseEntity.ok(candidateService.uploadCandidates(file));
        } catch (Exception e) {
            return ResponseEntity
                    .status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body("Upload failed: " + e.getMessage());
        }
    }

    @GetMapping("/download")
    public void downloadExcel(HttpServletResponse response) throws IOException {
        candidateService.downloadExcel(response);
    }

    @DeleteMapping("/delete")
    public ResponseEntity<?> deleteByEmail(@RequestParam("email") @Valid String email){
        return ResponseEntity.ok(candidateService.deleteByEmail(email));
    }

    @PutMapping("/update")
    public ResponseEntity<?> updateSingleCustomerInfo(@RequestBody @Valid CandidatePojo candidatePojo){
        return ResponseEntity.ok(candidateService.updateUserInfo(candidatePojo));
    }

    @PostMapping("/create")
    public ResponseEntity<?> createNewUser(@RequestBody @Valid CandidatePojo candidatePojo){
        return ResponseEntity.ok(candidateService.CreateNewUser(candidatePojo));
    }

   @GetMapping("/getJock")
    public ResponseEntity<?> getRandomJoke(){
        return candidateService.getJoke();
   }

}
