package com.repository;

import com.entity.Donor;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface DonorRepository extends JpaRepository<Donor, Long> {

    List<Donor> findByNameContainingIgnoreCase(String name);

    List<Donor> findByPhone(String phone);
}