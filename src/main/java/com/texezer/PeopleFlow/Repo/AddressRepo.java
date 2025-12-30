package com.texezer.PeopleFlow.Repo;

import com.texezer.PeopleFlow.Entity.Address;
import jakarta.persistence.Entity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface AddressRepo extends JpaRepository<Address, Integer> {
}
