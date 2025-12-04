//package com.va.week10.service;
//
//import java.util.UUID;
//
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.stereotype.Service;
//
//import com.va.week10.entity.Fees;
//import com.va.week10.repository.FeesRepository;
//
//import lombok.RequiredArgsConstructor;
//
//@Service
//@RequiredArgsConstructor
//public class FeesServiceImpl implements FeesService {
//
//	
//	@Autowired
//    FeesRepository repository;
//
//    @Override
//    public Fees calculateFees(Fees req) {
//
//        double total = req.getExchangeFees() + req.getTransactionFees();
//
//        Fees fee = new Fees();
//        fee.setId(UUID.randomUUID().toString());
//        fee.setExchangeFees(req.getExchangeFees());
//        fee.setTransactionFees(req.getTransactionFees());
//        fee.setTransactionId(req.getTransactionId());
//        fee.setTotalFees(total);
//
//        return repository.save(fee);
//    }
//}
