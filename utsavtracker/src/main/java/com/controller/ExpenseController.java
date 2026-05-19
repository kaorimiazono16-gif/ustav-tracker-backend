package com.controller;

import com.entity.Expense;
import com.service.UtsavService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/expenses")
public class ExpenseController {

    @Autowired
    private UtsavService utsavService;

    // GET all expenses
    @GetMapping
    public List<Expense> getAllExpenses() {
        return utsavService.getAllExpenses();
    }

    // GET expense by ID
    @GetMapping("/{id}")
    public ResponseEntity<Expense> getExpenseById(@PathVariable Long id) {
        return utsavService.getExpenseById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // GET expenses by category
    @GetMapping("/category/{category}")
    public List<Expense> getExpensesByCategory(@PathVariable String category) {
        return utsavService.getExpensesByCategory(category);
    }

    // GET total expenses
    @GetMapping("/total")
    public Map<String, Double> getTotalExpenses() {
        return Map.of("total", utsavService.getTotalExpenses());
    }

    // POST create expense
    @PostMapping
    public Expense createExpense(@RequestBody Expense expense) {
        return utsavService.saveExpense(expense);
    }

    // PUT update expense
    @PutMapping("/{id}")
    public ResponseEntity<Expense> updateExpense(@PathVariable Long id, @RequestBody Expense expense) {
        try {
            return ResponseEntity.ok(utsavService.updateExpense(id, expense));
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }

    // DELETE expense
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteExpense(@PathVariable Long id) {
        utsavService.deleteExpense(id);
        return ResponseEntity.noContent().build();
    }

    // GET summary/dashboard
    @GetMapping("/summary")
    public Map<String, Object> getSummary() {
        return utsavService.getSummary();
    }
}