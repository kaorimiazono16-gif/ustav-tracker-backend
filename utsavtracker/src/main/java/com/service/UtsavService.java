package com.service;

import com.entity.Donor;
import com.entity.Expense;
import com.entity.Payment;
import com.repository.DonorRepository;
import com.repository.ExpenseRepository;
import com.repository.PaymentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

@Service
public class UtsavService {

    @Autowired
    private DonorRepository donorRepository;

    @Autowired
    private PaymentRepository paymentRepository;

    @Autowired
    private ExpenseRepository expenseRepository;

    // ─────────────────────────────────────────────
    // DONOR OPERATIONS
    // ─────────────────────────────────────────────

    public List<Donor> getAllDonors() {
        return donorRepository.findAll();
    }

    public Optional<Donor> getDonorById(Long id) {
        return donorRepository.findById(id);
    }

    public List<Donor> searchDonorsByName(String name) {
        return donorRepository.findByNameContainingIgnoreCase(name);
    }

    public Donor saveDonor(Donor donor) {
        return donorRepository.save(donor);
    }

    public Donor updateDonor(Long id, Donor updatedDonor) {
        return donorRepository.findById(id).map(existing -> {
            existing.setName(updatedDonor.getName());
            existing.setPhone(updatedDonor.getPhone());
            existing.setEmail(updatedDonor.getEmail());
            existing.setAddress(updatedDonor.getAddress());
            return donorRepository.save(existing);
        }).orElseThrow(() -> new RuntimeException("Donor not found with id: " + id));
    }

    public void deleteDonor(Long id) {
        donorRepository.deleteById(id);
    }

    // ─────────────────────────────────────────────
    // PAYMENT OPERATIONS
    // ─────────────────────────────────────────────

    public List<Payment> getAllPayments() {
        return paymentRepository.findAll();
    }

    public Optional<Payment> getPaymentById(Long id) {
        return paymentRepository.findById(id);
    }

    public List<Payment> getPaymentsByDonor(Long donorId) {
        return paymentRepository.findByDonorId(donorId);
    }

    public Payment savePayment(Long donorId, Payment payment) {
        Donor donor = donorRepository.findById(donorId)
                .orElseThrow(() -> new RuntimeException("Donor not found with id: " + donorId));
        payment.setDonor(donor);
        return paymentRepository.save(payment);
    }

    public Payment updatePayment(Long id, Payment updatedPayment) {
        return paymentRepository.findById(id).map(existing -> {
            existing.setAmount(updatedPayment.getAmount());
            existing.setPaymentDate(updatedPayment.getPaymentDate());
            existing.setMode(updatedPayment.getMode());
            existing.setReferenceNumber(updatedPayment.getReferenceNumber());
            existing.setNotes(updatedPayment.getNotes());
            return paymentRepository.save(existing);
        }).orElseThrow(() -> new RuntimeException("Payment not found with id: " + id));
    }

    public void deletePayment(Long id) {
        paymentRepository.deleteById(id);
    }

    public Double getTotalPayments() {
        Double total = paymentRepository.getTotalPayments();
        return total != null ? total : 0.0;
    }

    // ─────────────────────────────────────────────
    // EXPENSE OPERATIONS
    // ─────────────────────────────────────────────

    public List<Expense> getAllExpenses() {
        return expenseRepository.findAll();
    }

    public Optional<Expense> getExpenseById(Long id) {
        return expenseRepository.findById(id);
    }

    public List<Expense> getExpensesByCategory(String category) {
        return expenseRepository.findByCategory(category);
    }

    public Expense saveExpense(Expense expense) {
        return expenseRepository.save(expense);
    }

    public Expense updateExpense(Long id, Expense updatedExpense) {
        return expenseRepository.findById(id).map(existing -> {
            existing.setTitle(updatedExpense.getTitle());
            existing.setCategory(updatedExpense.getCategory());
            existing.setAmount(updatedExpense.getAmount());
            existing.setExpenseDate(updatedExpense.getExpenseDate());
            existing.setPaidTo(updatedExpense.getPaidTo());
            existing.setNotes(updatedExpense.getNotes());
            return expenseRepository.save(existing);
        }).orElseThrow(() -> new RuntimeException("Expense not found with id: " + id));
    }

    public void deleteExpense(Long id) {
        expenseRepository.deleteById(id);
    }

    public Double getTotalExpenses() {
        Double total = expenseRepository.getTotalExpenses();
        return total != null ? total : 0.0;
    }

    // ─────────────────────────────────────────────
    // SUMMARY / DASHBOARD
    // ─────────────────────────────────────────────

    public Map<String, Object> getSummary() {
        double totalIncome = getTotalPayments();
        double totalExpenses = getTotalExpenses();

        Map<String, Object> summary = new HashMap<>();
        summary.put("totalDonors", donorRepository.count());
        summary.put("totalPayments", paymentRepository.count());
        summary.put("totalExpenses", expenseRepository.count());
        summary.put("totalIncome", totalIncome);
        summary.put("totalExpenseAmount", totalExpenses);
        summary.put("balance", totalIncome - totalExpenses);
        return summary;
    }
}