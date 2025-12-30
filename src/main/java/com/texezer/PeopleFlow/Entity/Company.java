package com.texezer.PeopleFlow.Entity;

import jakarta.persistence.*;

import java.util.HashSet;
import java.util.Set;

@Entity
@Table(name = "company")
public class Company {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private int id;

    private String companyName;

    private String companyAddress;

    @ManyToMany(mappedBy = "company", cascade = CascadeType.ALL)
    private Set<Candidate> candidateSet = new HashSet<>();

    public Company() {
    }

    public Company(String companyName, String companyAddress, Set<Candidate> candidateSet) {
        this.companyName = companyName;
        this.companyAddress = companyAddress;
        this.candidateSet = candidateSet;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getCompanyName() {
        return companyName;
    }

    public void setCompanyName(String companyName) {
        this.companyName = companyName;
    }

    public String getCompanyAddress() {
        return companyAddress;
    }

    public void setCompanyAddress(String companyAddress) {
        this.companyAddress = companyAddress;
    }

    public Set<Candidate> getCandidateSet() {
        return candidateSet;
    }

    public void setCandidateSet(Set<Candidate> candidateSet) {
        this.candidateSet = candidateSet;
    }
}
