//package com.va.week10.service;
//
//import java.util.UUID;
//
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.stereotype.Service;
//
//import com.va.week10.entity.AccountTransaction;
//import com.va.week10.repository.AccountTransactionRepository;
//
//import lombok.RequiredArgsConstructor;
//
//@Service
//@RequiredArgsConstructor
//public class AccountTransactionServiceImpl implements AccountTransactionService{
//	
//	@Autowired
//	AccountTransactionRepository accountTransactionRepository;
//	
//	
//	 @Override
//	    public AccountTransaction reserveStock(AccountTransaction req) {
//
//	        AccountTransaction tx = new AccountTransaction();
//	        tx.setId(UUID.randomUUID().toString());
//	        tx.setAccountNo(req.getAccountNo());
//	        tx.setTransactionDate(req.getTransactionDate());
//	        tx.setTransactionTime(req.getTransactionTime());
//	        tx.setQuantityOrVolume(req.getQuantityOrVolume());
//	        tx.setPrice(req.getPrice());
//	        tx.setTickerSymbol(req.getTickerSymbol());
//	        tx.setStatus("RESERVED");
//
//	        return accountTransactionRepository.save(tx);
//	    }
//
//}
