package com.va.week10.service;



import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.va.week10.entity.Order;
import com.va.week10.repository.OrderRepository;

@Service
public class OrderServiceImpl implements OrderService {
	
	@Autowired
	OrderRepository orderRepository;

    private static final String FILE_PATH = "orders.json";
    private final ObjectMapper objectMapper = new ObjectMapper();
    private List<Order> orders = new ArrayList<>();

    public OrderServiceImpl() {
        loadOrdersFromFile();
    }

    @Override
    public Order placeOrder(Order orderRequest) {
        double totalValue = orderRequest.getQuotePrice() != null && orderRequest.getVolume() > 0
                ? orderRequest.getQuotePrice().doubleValue() * orderRequest.getVolume()
                : 0.0;

        Order order = new Order();
        order.setId(UUID.randomUUID().toString());
        order.setStockName(orderRequest.getStockName());
        order.setTickerSymbol(orderRequest.getTickerSymbol());
        order.setQuotePrice(orderRequest.getQuotePrice());
        order.setPreviousClosePrice(orderRequest.getPreviousClosePrice());
        order.setOpenPrice(orderRequest.getOpenPrice());
        order.setBid(orderRequest.getBid());
        order.setAsk(orderRequest.getAsk());
        order.setVolume(orderRequest.getVolume());
        order.setStatus("PLACED");

        orders.add(order);
        saveOrdersToFile();
        orderRepository.save(order);

        System.out.println("✅ Order saved: " + order.getStockName() + " | Total Value: " + totalValue);
        return order;
    }

    @Override
    public List<Order> getAllOrders() {
        return orderRepository.findAll();
    }

    /** Helper: Load JSON data when app starts */
    private void loadOrdersFromFile() {
        File file = new File(FILE_PATH);
        if (file.exists()) {
            try {
                orders = objectMapper.readValue(file, new TypeReference<List<Order>>() {});
                System.out.println("📂 Loaded " + orders.size() + " orders from " + FILE_PATH);
            } catch (IOException e) {
                System.err.println("⚠️ Could not read existing orders.json: " + e.getMessage());
            }
        }
    }

    /** Helper: Save JSON file every time a new order is added */
    private void saveOrdersToFile() {
        try {
            objectMapper.writerWithDefaultPrettyPrinter().writeValue(new File(FILE_PATH), orders);
        } catch (IOException e) {
            System.err.println("⚠️ Error writing to orders.json: " + e.getMessage());
        }
    }
}
