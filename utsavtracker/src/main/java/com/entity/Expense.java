package com.entity;

import jakarta.persistence.*;
import java.time.LocalDate;

@Entity
@Table(name = "expenses")
public class Expense {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String title;

    private String category;        // Decoration, Food, Sound, Pooja, Miscellaneous

    @Column(nullable = false)
    private Double amount;

    private LocalDate expenseDate;

    private String paidTo;

    private String notes;

    // ── Constructors ──────────────────────────────
    public Expense() {}

    public Expense(Long id, String title, String category, Double amount,
                   LocalDate expenseDate, String paidTo, String notes) {
        this.id = id;
        this.title = title;
        this.category = category;
        this.amount = amount;
        this.expenseDate = expenseDate;
        this.paidTo = paidTo;
        this.notes = notes;
    }

    // ── Getters ───────────────────────────────────
    public Long getId()               { return id; }
    public String getTitle()          { return title; }
    public String getCategory()       { return category; }
    public Double getAmount()         { return amount; }
    public LocalDate getExpenseDate() { return expenseDate; }
    public String getPaidTo()         { return paidTo; }
    public String getNotes()          { return notes; }

    // ── Setters ───────────────────────────────────
    public void setId(Long id)                       { this.id = id; }
    public void setTitle(String title)               { this.title = title; }
    public void setCategory(String category)         { this.category = category; }
    public void setAmount(Double amount)             { this.amount = amount; }
    public void setExpenseDate(LocalDate expenseDate){ this.expenseDate = expenseDate; }
    public void setPaidTo(String paidTo)             { this.paidTo = paidTo; }
    public void setNotes(String notes)               { this.notes = notes; }
}