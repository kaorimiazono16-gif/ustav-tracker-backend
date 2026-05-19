package com.entity;

import jakarta.persistence.*;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import java.time.LocalDate;

@Entity
@Table(name = "payments")
public class Payment {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private Double amount;

    private LocalDate paymentDate;

    private String mode;            // CASH, UPI, CHEQUE, BANK_TRANSFER

    private String referenceNumber;

    private String notes;

    // EAGER so donor name loads with payment
    // JsonIgnoreProperties stops infinite loop
    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "donor_id", nullable = false)
    @JsonIgnoreProperties({"payments", "hibernateLazyInitializer", "handler"})
    private Donor donor;

    // ── Constructors ──────────────────────────────
    public Payment() {}

    public Payment(Long id, Double amount, LocalDate paymentDate, String mode,
                   String referenceNumber, String notes, Donor donor) {
        this.id = id;
        this.amount = amount;
        this.paymentDate = paymentDate;
        this.mode = mode;
        this.referenceNumber = referenceNumber;
        this.notes = notes;
        this.donor = donor;
    }

    // ── Getters ───────────────────────────────────
    public Long getId()                  { return id; }
    public Double getAmount()            { return amount; }
    public LocalDate getPaymentDate()    { return paymentDate; }
    public String getMode()              { return mode; }
    public String getReferenceNumber()   { return referenceNumber; }
    public String getNotes()             { return notes; }
    public Donor getDonor()              { return donor; }

    // ── Setters ───────────────────────────────────
    public void setId(Long id)                         { this.id = id; }
    public void setAmount(Double amount)               { this.amount = amount; }
    public void setPaymentDate(LocalDate paymentDate)  { this.paymentDate = paymentDate; }
    public void setMode(String mode)                   { this.mode = mode; }
    public void setReferenceNumber(String ref)         { this.referenceNumber = ref; }
    public void setNotes(String notes)                 { this.notes = notes; }
    public void setDonor(Donor donor)                  { this.donor = donor; }
}