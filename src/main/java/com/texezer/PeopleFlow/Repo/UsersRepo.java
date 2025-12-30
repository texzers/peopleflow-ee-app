package com.texezer.PeopleFlow.Repo;

import com.texezer.PeopleFlow.Entity.Users;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface UsersRepo extends JpaRepository<Users, Integer> {
    Optional<Users> findByUserName(String username);

    Optional<Users> findByEmail(String emailAddress);
}
