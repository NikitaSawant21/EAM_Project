package com.example.demo;



import lombok.RequiredArgsConstructor;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/market")
@RequiredArgsConstructor
public class MarketController {

	@Autowired
    MarketService service;

    @PostMapping("/place")
    public MarketOrder placeOrder(@RequestBody MarketOrder order) {
        return service.placeMarketOrder(order);
    }
}
