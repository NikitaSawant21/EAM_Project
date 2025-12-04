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
public class FeesServiceImpl implements FeesService {

	@Autowired
    FeesRepository repository;
    private final ObjectMapper objectMapper = new ObjectMapper();
    private static final String FILE_PATH = "fees.json";

    @Override
    public Fees calculateFees(Fees req) {

        double total = req.getExchangeFees() + req.getTransactionFees();

        Fees fee = new Fees();
        fee.setId(UUID.randomUUID().toString());
        fee.setExchangeFees(req.getExchangeFees());
        fee.setTransactionFees(req.getTransactionFees());
        fee.setTransactionId(req.getTransactionId());
        fee.setTotalFees(total);

        // 1) Save to Mongo
        Fees saved = repository.save(fee);

        // 2) Save to JSON
        saveToJson(saved);

        return saved;
    }

    private void saveToJson(Fees fees) {
        try {
            File file = new File(FILE_PATH);
            List<Fees> list;

            if (file.exists()) {
                list = objectMapper.readValue(file, new TypeReference<List<Fees>>() {});
            } else {
                list = new ArrayList<>();
            }

            list.add(fees);

            objectMapper.writerWithDefaultPrettyPrinter()
                    .writeValue(file, list);

            System.out.println("Saved fees record to " + FILE_PATH);
        } catch (Exception e) {
            System.out.println("Error writing fees.json: " + e.getMessage());
        }
    }
}
