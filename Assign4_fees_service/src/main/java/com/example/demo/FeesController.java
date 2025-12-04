package com.example.demo;

import lombok.RequiredArgsConstructor;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/fees")
@RequiredArgsConstructor
public class FeesController {

	@Autowired
    FeesService service;

    @PostMapping("/calculate")
    public Fees calculate(@RequestBody Fees req) {
        return service.calculateFees(req);
    }
}
