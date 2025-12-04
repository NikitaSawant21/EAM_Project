package com.va.week10.controller;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

import com.va.week10.entity.Order;
import com.va.week10.service.OrderService;

import lombok.RequiredArgsConstructor;

@Controller
@EnableDiscoveryClient
@RequiredArgsConstructor
public class OrderViewController {

	@Autowired
    OrderService orderService;


    @GetMapping("/order")
    public String showOrders(Model model) {
        model.addAttribute("order", new Order());
        model.addAttribute("orders", orderService.getAllOrders());
        return "order_form";
    }

    // Handle form submit
    @PostMapping("/placeOrder")
    public String placeOrder(@ModelAttribute Order order) {
        orderService.placeOrder(order);
        return "redirect:/";
    }
}
