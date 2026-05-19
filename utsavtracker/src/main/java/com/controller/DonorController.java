package com.controller;

import com.entity.Donor;
import com.service.UtsavService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/donors")
public class DonorController {

    @Autowired
    private UtsavService utsavService;

    // GET all donors
    @GetMapping
    public List<Donor> getAllDonors() {
        return utsavService.getAllDonors();
    }

    // GET donor by ID
    @GetMapping("/{id}")
    public ResponseEntity<Donor> getDonorById(@PathVariable Long id) {
        return utsavService.getDonorById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // GET search donors by name
    @GetMapping("/search")
    public List<Donor> searchDonors(@RequestParam String name) {
        return utsavService.searchDonorsByName(name);
    }

    // POST create donor
    @PostMapping
    public Donor createDonor(@RequestBody Donor donor) {
        return utsavService.saveDonor(donor);
    }

    // PUT update donor
    @PutMapping("/{id}")
    public ResponseEntity<Donor> updateDonor(@PathVariable Long id, @RequestBody Donor donor) {
        try {
            return ResponseEntity.ok(utsavService.updateDonor(id, donor));
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }

    // DELETE donor
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteDonor(@PathVariable Long id) {
        utsavService.deleteDonor(id);
        return ResponseEntity.noContent().build();
    }
}