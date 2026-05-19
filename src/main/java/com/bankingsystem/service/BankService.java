package com.bankingsystem.service;

import java.util.List;

import org.jspecify.annotations.Nullable;

import com.bankingsystem.dto.ResponseStructure;
import com.bankingsystem.entity.Bank;

public interface BankService {

    ResponseStructure<Bank> createBank(Bank bank);
    ResponseStructure<List<Bank>> getAllBanks();
    
	@Nullable
	ResponseStructure<Bank> getBankById(Long bankId);
	
	ResponseStructure<String> deleteBank(Long bankId);
}