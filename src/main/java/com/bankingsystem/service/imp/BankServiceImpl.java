package com.bankingsystem.service.imp;

import com.bankingsystem.entity.Bank;
import com.bankingsystem.repository.BankRepository;
import com.bankingsystem.service.BankService;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class BankServiceImpl implements BankService {

    private final BankRepository repo;

    // Constructor Injection
    public BankServiceImpl(BankRepository repo) {
        this.repo = repo;
    }

    @Override
    public Bank createBank(Bank bank) {

        // 🔹 IFSC must be unique
        Optional<Bank> existingIfsc = repo.findByIfscCode(bank.getIfscCode());
        if (existingIfsc.isPresent()) {
            throw new RuntimeException("IFSC already exists");
        }

        // 🔹 Contact must be unique
        Optional<Bank> existingContact = repo.findByContact(bank.getContact());
        if (existingContact.isPresent()) {
            throw new RuntimeException("Contact already exists");
        }

        // 🔹 Contact must be 10 digits
        if (bank.getContact() == null || bank.getContact().length() != 10) {
            throw new RuntimeException("Contact must be 10 digits");
        }

        // Save bank into DB
        return repo.save(bank);
    }
}