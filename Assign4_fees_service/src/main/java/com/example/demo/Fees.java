package com.example.demo;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

@Document(collection = "fees")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Fees {

    @Id
    private String id;

    private Double exchangeFees;
    private Double transactionFees;
    private String transactionId;
    private Double totalFees;
	public Fees() {
		super();
		// TODO Auto-generated constructor stub
	}
	public Fees(String id, Double exchangeFees, Double transactionFees, String transactionId, Double totalFees) {
		super();
		this.id = id;
		this.exchangeFees = exchangeFees;
		this.transactionFees = transactionFees;
		this.transactionId = transactionId;
		this.totalFees = totalFees;
	}
	public String getId() {
		return id;
	}
	public void setId(String id) {
		this.id = id;
	}
	public Double getExchangeFees() {
		return exchangeFees;
	}
	public void setExchangeFees(Double exchangeFees) {
		this.exchangeFees = exchangeFees;
	}
	public Double getTransactionFees() {
		return transactionFees;
	}
	public void setTransactionFees(Double transactionFees) {
		this.transactionFees = transactionFees;
	}
	public String getTransactionId() {
		return transactionId;
	}
	public void setTransactionId(String transactionId) {
		this.transactionId = transactionId;
	}
	public Double getTotalFees() {
		return totalFees;
	}
	public void setTotalFees(Double totalFees) {
		this.totalFees = totalFees;
	}
	
    
    
    	
    
    
    
}
