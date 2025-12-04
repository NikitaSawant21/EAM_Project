package com.example.demo;



import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import lombok.RequiredArgsConstructor;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.io.File;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class MarketServiceImpl implements MarketService {

	@Autowired
    MarketOrderRepository repository;
    private final ObjectMapper objectMapper = new ObjectMapper();
    private static final String FILE_PATH = "market_orders.json";

    @Override
    public MarketOrder placeMarketOrder(MarketOrder req) {

        MarketOrder mo = new MarketOrder();
        mo.setId(UUID.randomUUID().toString());
        mo.setTickerSymbol(req.getTickerSymbol());
        mo.setStockName(req.getStockName());
        mo.setQuotePrice(req.getQuotePrice());
        mo.setOpenPrice(req.getOpenPrice());
        mo.setClosePrice(req.getClosePrice());
        mo.setVolume(req.getVolume());
        mo.setBid(req.getBid());
        mo.setAsk(req.getAsk());
        mo.setExchange(req.getExchange());
        mo.setStatus("SENT_TO_EXCHANGE");

        // 1) Save to MongoDB
        MarketOrder saved = repository.save(mo);

        // 2) Save to JSON file
        saveToJson(saved);

        return saved;
    }

    private void saveToJson(MarketOrder order) {
        try {
            File file = new File(FILE_PATH);
            List<MarketOrder> list;

            if (file.exists()) {
                list = objectMapper.readValue(file, new TypeReference<List<MarketOrder>>() {});
            } else {
                list = new ArrayList<>();
            }

            list.add(order);

            objectMapper.writerWithDefaultPrettyPrinter()
                    .writeValue(file, list);

            System.out.println("Saved market order to " + FILE_PATH);
        } catch (Exception e) {
            System.out.println("Error writing market_orders.json: " + e.getMessage());
        }
    }
}
