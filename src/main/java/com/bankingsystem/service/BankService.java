package com.bankingsystem.service;

import com.bankingsystem.dto.ResponseStructure;
import com.bankingsystem.entity.Bank;

public interface BankService {

    ResponseStructure<Bank> createBank(Bank bank);
}