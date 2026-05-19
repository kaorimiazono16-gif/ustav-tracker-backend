package com.entity;

import jakarta.persistence.*;
import com.fasterxml.jackson.annotation.JsonIgnore;
import java.util.List;

@Entity
@Table(name = "donors")
public class Donor {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String name;

    private String phone;

    private String email;

    private String address;

    @JsonIgnore
    @OneToMany(mappedBy = "donor", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    private List<Payment> payments;

    // ── Constructors ──────────────────────────────
    public Donor() {}

    public Donor(Long id, String name, String phone, String email, String address) {
        this.id = id;
        this.name = name;
        this.phone = phone;
        this.email = email;
        this.address = address;
    }

    // ── Getters ───────────────────────────────────
    public Long getId()          { return id; }
    public String getName()      { return name; }
    public String getPhone()     { return phone; }
    public String getEmail()     { return email; }
    public String getAddress()   { return address; }
    public List<Payment> getPayments() { return payments; }

    // ── Setters ───────────────────────────────────
    public void setId(Long id)             { this.id = id; }
    public void setName(String name)       { this.name = name; }
    public void setPhone(String phone)     { this.phone = phone; }
    public void setEmail(String email)     { this.email = email; }
    public void setAddress(String address) { this.address = address; }
    public void setPayments(List<Payment> payments) { this.payments = payments; }
}