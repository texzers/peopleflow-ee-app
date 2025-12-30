package com.texezer.PeopleFlow.Repo;

import com.texezer.PeopleFlow.Entity.Company;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface CompanyRepo extends JpaRepository<Company, Integer> {
    Optional<Company> findByCompanyName(String companyName);
}
