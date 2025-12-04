//package com.va.week10.controller;
//
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.web.bind.annotation.PostMapping;
//import org.springframework.web.bind.annotation.RequestBody;
//import org.springframework.web.bind.annotation.RequestMapping;
//import org.springframework.web.bind.annotation.RestController;
//
//import com.va.week10.entity.AccountTransaction;
//import com.va.week10.service.AccountTransactionService;
//
//import lombok.RequiredArgsConstructor;
//
//@RestController
//@RequestMapping("/api/account")
//@RequiredArgsConstructor
//public class AccountTransactionController {
//	
//	@Autowired
//	AccountTransactionService service;
//
//	
//	
//	@PostMapping("/reserve")
//    public AccountTransaction reserve(@RequestBody AccountTransaction req) {
//        return service.reserveStock(req);
//    }
//
//}
