//package com.va.week10.controller;
//
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.web.bind.annotation.PostMapping;
//import org.springframework.web.bind.annotation.RequestBody;
//import org.springframework.web.bind.annotation.RequestMapping;
//import org.springframework.web.bind.annotation.RestController;
//
//import com.va.week10.entity.Fees;
//import com.va.week10.service.FeesService;
//
//import lombok.RequiredArgsConstructor;
//
//@RestController
//@RequestMapping("/api/fees")
//@RequiredArgsConstructor
//public class FeesController {
//
//	@Autowired
//    FeesService service;
//
//    @PostMapping("/calculate")
//    public Fees calculate(@RequestBody Fees req) {
//        return service.calculateFees(req);
//    }
//}
