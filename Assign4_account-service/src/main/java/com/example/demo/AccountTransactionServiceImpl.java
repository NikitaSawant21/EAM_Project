package com.example.demo;



import java.io.File;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class AccountTransactionServiceImpl implements AccountTransactionService {

	@Autowired
    AccountTransactionRepository repository;
    private final ObjectMapper objectMapper = new ObjectMapper();
    private static final String FILE_PATH = "account_transactions.json";

    @Override
    public AccountTransaction reserveStock(AccountTransaction req) {

        AccountTransaction tx = new AccountTransaction();
        tx.setId(UUID.randomUUID().toString());
        tx.setAccountNo(req.getAccountNo());
        tx.setTransactionDate(req.getTransactionDate());
        tx.setTransactionTime(req.getTransactionTime());
        tx.setQuantityOrVolume(req.getQuantityOrVolume());
        tx.setPrice(req.getPrice());
        tx.setTickerSymbol(req.getTickerSymbol());
        tx.setStatus("RESERVED");

        // 1) Save to MongoDB
        AccountTransaction saved = repository.save(tx);

        // 2) Save to JSON file
        saveToJson(saved);

        return saved;
    }

    private void saveToJson(AccountTransaction tx) {
        try {
            File file = new File(FILE_PATH);
            List<AccountTransaction> list;

            if (file.exists()) {
                list = objectMapper.readValue(file, new TypeReference<List<AccountTransaction>>() {});
            } else {
                list = new ArrayList<>();
            }

            list.add(tx);

            objectMapper.writerWithDefaultPrettyPrinter()
                    .writeValue(file, list);

            System.out.println("Saved account transaction to " + FILE_PATH);
        } catch (Exception e) {
            System.out.println("Error writing account_transactions.json: " + e.getMessage());
        }
    }
}
