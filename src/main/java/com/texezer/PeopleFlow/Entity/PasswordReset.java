package com.texezer.PeopleFlow.Entity;
import jakarta.persistence.*;

import java.time.Instant;

@Entity
public class PasswordReset {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    private String email;

    private String token;

    @Column(nullable = false, unique = true)
    private Instant expiry;

    public PasswordReset(String email, String token, Instant expiry) {
        this.email = email;
        this.token = token;
        this.expiry = expiry;
    }

    public PasswordReset() {
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getToken() {
        return token;
    }

    public void setToken(String token) {
        this.token = token;
    }

    public Instant getExpiry() {
        return expiry;
    }

    public void setExpiry(Instant expiry) {
        this.expiry = expiry;
    }
}

