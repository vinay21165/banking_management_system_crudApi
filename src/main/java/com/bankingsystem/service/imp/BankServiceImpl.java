package com.bankingsystem.service.imp;

import com.bankingsystem.dto.ResponseStructure;
import com.bankingsystem.entity.Bank;
import com.bankingsystem.repository.BankRepository;
import com.bankingsystem.service.BankService;

import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class BankServiceImpl implements BankService {

    private final BankRepository repo;  //“This is constructor injection. Spring automatically injects the BankRepository dependency into the service class through the constructor. 
                                       //  Using final makes the dependency immutable and safer.”

    public BankServiceImpl(BankRepository repo) {
        this.repo = repo;
    }

    @Override
    public ResponseStructure<Bank> createBank(Bank bank) {

        // Address should not be null
        if (bank.getAddress() == null) {
            throw new RuntimeException("Address should not be null");
        }

        // IFSC unique validation
        Optional<Bank> existingIfsc =
                repo.findByIfscCode(bank.getIfscCode());

        if (existingIfsc.isPresent()) {
            throw new RuntimeException("IFSC already exists");
        }

        // Contact unique validation
        Optional<Bank> existingContact =
                repo.findByContact(bank.getContact());

        if (existingContact.isPresent()) {
            throw new RuntimeException("Contact already exists");
        }

        // Contact length validation
        if (bank.getContact().length() != 10) {
            throw new RuntimeException("Contact must be 10 digits");
        }

        // Save bank
        Bank savedBank = repo.save(bank);

        // Create response structure
        ResponseStructure<Bank> structure =
                new ResponseStructure<>();

        structure.setStatusCode(201);
        structure.setMessage("Bank Saved Successfully");
        structure.setData(savedBank);

        return structure;
    }
    
    @Override
    public ResponseStructure<List<Bank>> getAllBanks(){
    	List<Bank> banks=repo.findAll();
    	
    	ResponseStructure<List<Bank>> structure =
                new ResponseStructure<>();

        structure.setStatusCode(200);
        structure.setMessage("All Banks Fetched Successfully");
        structure.setData(banks);

        return structure;
    }

	@Override
	public ResponseStructure<Bank> getBankById(Long bankId) {
	   Optional<Bank> optionalBank =repo.findById(bankId); //Used to safely handle null values.
	   
	   if (optionalBank.isEmpty()) {    //Checks whether bank exists or not.
		   throw new RuntimeException("Bank Id Not found");
	   }
	   Bank bank =optionalBank.get(); //Extracts Bank object from Optional.
	   ResponseStructure<Bank> structure=new ResponseStructure<>();
	   structure.setStatusCode(200);
	   structure.setMessage("Bank Found SuccessFully");
	   structure.setData(bank);
	   return structure;
	}

	@Override
	public ResponseStructure<String> deleteBank(Long bankId) {
	      
		 Optional<Bank> optionalBank =
		            repo.findById(bankId);

		    if (optionalBank.isEmpty()) {
		        throw new RuntimeException("Bank Id Not Found");
		    }

		    // Delete bank
		    repo.deleteById(bankId);

		    // Create response
		    ResponseStructure<String> structure =
		            new ResponseStructure<>();

		    structure.setStatusCode(200);
		    structure.setMessage("Bank Deleted Successfully");
		   // structure.setData("Deleted");

		    return structure;
	}



	
}