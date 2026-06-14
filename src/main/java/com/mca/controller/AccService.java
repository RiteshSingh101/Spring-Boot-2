package com.mca.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.mca.entity.Account;
import com.mca.repo.AccountRepo;

import jakarta.transaction.Transactional;

@Service
public class AccService {
	
	@Autowired
	private AccountRepo repo;
	
	@Transactional(rollbackOn = Exception.class)
	public void transfer(Long from, Long to, Double amount) {
		Account fromAcc = repo.findById(from).orElseThrow(() -> new RuntimeException("not found"));
		
		Account toAcc = repo.findById(to).orElseThrow(()-> new RuntimeException("not found"));
		
		fromAcc.setBalance(fromAcc.getBalance() - amount);
		
		repo.save(fromAcc);
		
		toAcc.setBalance(toAcc.getBalance() + amount);

//		// exception
//		int a = 10 / 0;
		
		repo.save(toAcc);
	}
}
