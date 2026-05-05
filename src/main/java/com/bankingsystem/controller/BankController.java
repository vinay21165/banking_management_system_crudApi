package com.bankingsystem.controller;

import com.bankingsystem.entity.Bank;
import com.bankingsystem.service.BankService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/bank")
public class BankController {

    private final BankService service;

    public BankController(BankService service) {
        this.service = service;
    }

    // CREATE BANK API 
    @PostMapping("/create")
    public ResponseEntity<Bank> createBank(@RequestBody Bank bank) {

        Bank savedBank = service.createBank(bank);

        return new ResponseEntity<>(savedBank, HttpStatus.CREATED);
    }
}