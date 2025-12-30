package com.texezer.PeopleFlow.Services;

import com.texezer.PeopleFlow.Entity.PasswordReset;
import com.texezer.PeopleFlow.Entity.Users;
import com.texezer.PeopleFlow.Pojo.ResetPassword;
import com.texezer.PeopleFlow.Pojo.UsersPojo;
import com.texezer.PeopleFlow.Repo.PasswordTokenRepo;
import com.texezer.PeopleFlow.Repo.UsersRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.Optional;
import java.util.UUID;

@Service
public class SecurityServices {

    @Autowired
    private UsersRepo usersRepo;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Autowired
    private PasswordTokenRepo passwordTokenRepo;

    public String signUp(UsersPojo pojo) {
        Users user = new Users(
                pojo.getUserName(),
                pojo.getEmail(),
                passwordEncoder.encode(pojo.getPassword()),
                pojo.getRole()
        );
        usersRepo.save(user);
        return "User created successfully";
    }

}
