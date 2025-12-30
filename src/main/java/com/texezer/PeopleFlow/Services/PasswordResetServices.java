package com.texezer.PeopleFlow.Services;

import com.texezer.PeopleFlow.Entity.PasswordReset;
import com.texezer.PeopleFlow.Entity.Users;
import com.texezer.PeopleFlow.Pojo.ResetPassword;
import com.texezer.PeopleFlow.Repo.PasswordTokenRepo;
import com.texezer.PeopleFlow.Repo.UsersRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.util.Optional;
import java.util.concurrent.ThreadLocalRandom;

@Service
public class PasswordResetServices {

    @Autowired
    private PasswordTokenRepo passwordTokenRepo;

    @Autowired
    private JavaMailSender javaMailSender;

    @Autowired
    private UsersRepo usersRepo;

    @Autowired
    private PasswordEncoder passwordEncoder;

    public String sendResetToken(String email){

        String token = String.valueOf(ThreadLocalRandom.current().nextInt(1000, 10000));

        PasswordReset passwordReset = new PasswordReset();
        passwordReset.setEmail(email);
        passwordReset.setToken(token);
        passwordReset.setExpiry(Instant.now().plusSeconds(900));

        passwordTokenRepo.save(passwordReset);

        setJavaMailSender(email, token);
        return "password reset otp send to "+ email;

    }

    public String resetPassword(ResetPassword resetPassword) {

        Optional<Users> userOpt =
                usersRepo.findByEmail(resetPassword.getEmailAddress());

        Optional<PasswordReset> tokenOpt =
                passwordTokenRepo.findByEmail(resetPassword.getEmailAddress());

        if (userOpt.isEmpty() || tokenOpt.isEmpty()) {
            return "Invalid user or token";
        }

        PasswordReset passwordReset = tokenOpt.get();

        if (!passwordReset.getToken()
                .equals(resetPassword.getAuthCode())) {
            return "Invalid reset token";
        }

        Users user = userOpt.get();
        user.setPassword(passwordEncoder.encode(resetPassword.getNewPassword())
        );

        usersRepo.save(user);

        // delete token after successful reset
        passwordTokenRepo.delete(passwordReset);

        return "Password updated successfully";
    }

    private void setJavaMailSender(String email, String token){
        SimpleMailMessage msg = new SimpleMailMessage();
        msg.setTo(email);
        msg.setSubject("Password Reset Code");
        msg.setText("Password reset otp here"+ token);
        javaMailSender.send(msg);

    }
}
