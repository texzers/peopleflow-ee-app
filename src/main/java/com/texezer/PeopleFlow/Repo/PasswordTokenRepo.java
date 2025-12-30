package com.texezer.PeopleFlow.Repo;

import com.texezer.PeopleFlow.Entity.PasswordReset;
import com.texezer.PeopleFlow.Entity.Users;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface PasswordTokenRepo extends JpaRepository<PasswordReset,Integer> {

    Optional<PasswordReset> findByEmail(String emailAddress);

    void deleteByEmail(String email);
}
