package com.texezer.PeopleFlow.Controller;

import com.texezer.PeopleFlow.Pojo.ResetPassword;
import com.texezer.PeopleFlow.Pojo.UsersPojo;
import com.texezer.PeopleFlow.Services.PasswordResetServices;
import com.texezer.PeopleFlow.Services.SecurityServices;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/1.0/security")
public class SecurityController {

    @Autowired
    private SecurityServices securityServices;

    @Autowired
    private PasswordResetServices passwordResetServices;

    @PostMapping("/signUp")
    public ResponseEntity<String> signUp(@RequestBody UsersPojo pojo) {
        return ResponseEntity.ok(
                securityServices.signUp(pojo)
        );
    }

    @PostMapping("/sendResetToken/{email}")
    public ResponseEntity<String> sendResetToken(
            @PathVariable String email) {

        return ResponseEntity.ok(passwordResetServices.sendResetToken(email));
    }

    @PostMapping("/resetPassword")
    public ResponseEntity<String> resetPassword(@RequestBody ResetPassword resetPassword) {
        return ResponseEntity.ok(passwordResetServices.resetPassword(resetPassword));
    }
}
