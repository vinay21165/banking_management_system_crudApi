package com.bankingsystem.repository;

import com.bankingsystem.entity.Bank; 
import org.springframework.data.jpa.repository.JpaRepository; 
// Importing JpaRepository which provides built-in CRUD operations

import java.util.Optional; 
// Optional is used to handle null values safely (avoids NullPointerException)

public interface BankRepository extends JpaRepository<Bank, Long> {
    // Bank = Entity class
    // Long = Type of primary key (bankId)

    Optional<Bank> findByIfscCode(String ifscCode); // Returns Optional<Bank> (safe handling if no data found)
    Optional<Bank> findByContact(String contact);        // Also returns Optional to avoid null issues

   
}