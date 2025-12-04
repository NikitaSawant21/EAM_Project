package com.example.demo;


import java.io.File;
import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.client.RestTemplate;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;

import lombok.RequiredArgsConstructor;

@Controller
@RequiredArgsConstructor
public class UiController {

	
	@Autowired
    RestTemplate restTemplate;
    private final ObjectMapper objectMapper = new ObjectMapper();

    // JSON file names
    private static final String ORDER_JSON = "ui_orders.json";
    private static final String ACCOUNT_JSON = "ui_account.json";
    private static final String FEES_JSON = "ui_fees.json";
    private static final String MARKET_JSON = "ui_market.json";

    @GetMapping("/")
    public String home(Model model) {
        model.addAttribute("order", new OrderDto());
        model.addAttribute("accountTx", new AccountTxDto());
        model.addAttribute("fees", new FeesDto());
        model.addAttribute("market", new MarketDto());
        return "dashboard";
    }

    // -----------------------------
    // ORDER
    // -----------------------------
    @PostMapping("/placeOrder")
    public String placeOrder(@ModelAttribute("order") OrderDto order, Model model) {

        // Call backend service
        restTemplate.postForObject(
                "http://order-service/api/orders",
                order,
                Object.class
        );

        // Save to JSON file
        saveToJson(ORDER_JSON, order);

        model.addAttribute("messageOrder", "Order placed successfully!");
        return "redirect:/";
    }

    // -----------------------------
    // ACCOUNT TRANSACTION
    // -----------------------------
    @PostMapping("/reserveAccount")
    public String reserveAccount(@ModelAttribute("accountTx") AccountTxDto tx, Model model) {

        restTemplate.postForObject(
                "http://account-service/api/account/reserve",
                tx,
                Object.class
        );

        saveToJson(ACCOUNT_JSON, tx);

        model.addAttribute("messageAccount", "Account reserved successfully!");
        return "redirect:/";
    }

    // -----------------------------
    // FEES
    // -----------------------------
    @PostMapping("/calculateFees")
    public String calculateFees(@ModelAttribute("fees") FeesDto fees, Model model) {

        restTemplate.postForObject(
                "http://fees-service/api/fees/calculate",
                fees,
                Object.class
        );

        saveToJson(FEES_JSON, fees);

        model.addAttribute("messageFees", "Fees calculated successfully!");
        return "redirect:/";
    }

    // -----------------------------
    // MARKET ORDER
    // -----------------------------
    @PostMapping("/placeMarketOrder")
    public String placeMarketOrder(@ModelAttribute("market") MarketDto market, Model model) {

        restTemplate.postForObject(
                "http://market-service/api/market/place",
                market,
                Object.class
        );

        saveToJson(MARKET_JSON, market);

        model.addAttribute("messageMarket", "Market order sent successfully!");
        return "redirect:/";
    }

    // -----------------------------
    // JSON SAVE HELPER
    // -----------------------------
    private <T> void saveToJson(String fileName, T data) {
        try {
            File file = new File(fileName);
            List<T> list;

            // Load existing JSON
            if (file.exists()) {
                list = objectMapper.readValue(file, new TypeReference<List<T>>() {});
            } else {
                list = new ArrayList<>();
            }

            list.add(data);

            objectMapper.writerWithDefaultPrettyPrinter()
                    .writeValue(file, list);

            System.out.println("Saved to JSON: " + fileName);

        } catch (Exception e) {
            System.out.println("JSON write error: " + e.getMessage());
        }
    }
}
