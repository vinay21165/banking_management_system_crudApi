package com.bankingsystem.controller;

import com.bankingsystem.dto.ResponseStructure;
import com.bankingsystem.entity.Bank;
import com.bankingsystem.service.BankService;

import java.util.List;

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

    @PostMapping("/create")
    public ResponseEntity<ResponseStructure<Bank>>
    createBank(@RequestBody Bank bank) {

        return new ResponseEntity<>(service.createBank(bank),HttpStatus.CREATED);
    }
    
    //GetAllBank 
    
    @GetMapping("/getAll")
    public ResponseEntity<ResponseStructure<List<Bank>>> getAllBanks(){
    	return new ResponseEntity<>(service.getAllBanks(),HttpStatus.OK);
    }
    
    @GetMapping("/getById/{bankId}")
    public ResponseEntity<ResponseStructure<Bank>> getBankById(@PathVariable Long bankId) {

        return new ResponseEntity<>(service.getBankById(bankId),HttpStatus.OK);
    }
    
    @DeleteMapping("/delete/{bankId}")
    public ResponseEntity<ResponseStructure<String>>
    deleteBank(@PathVariable Long bankId) {

        return new ResponseEntity<>(service.deleteBank(bankId),HttpStatus.OK);
    }
}