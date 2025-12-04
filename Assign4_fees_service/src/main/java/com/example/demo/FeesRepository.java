package com.example.demo;



import org.springframework.data.mongodb.repository.MongoRepository;

public interface FeesRepository extends MongoRepository<Fees, String> {
}

