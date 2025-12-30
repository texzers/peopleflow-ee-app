package com.texezer.PeopleFlow.Pojo;


import java.util.HashSet;
import java.util.Set;

public class CompanyPojo {

    private String companyName;

    private String companyAddress;


    public CompanyPojo() {
    }

    public CompanyPojo(String companyName, String companyAddress) {
        this.companyName = companyName;
        this.companyAddress = companyAddress;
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

}

