package com.example.demo;

import lombok.Data;

@Data
public class FeesDto {
    private double exchangeFees;
    private double transactionFees;
    private String transactionId;
	public double getExchangeFees() {
		return exchangeFees;
	}
	public void setExchangeFees(double exchangeFees) {
		this.exchangeFees = exchangeFees;
	}
	public double getTransactionFees() {
		return transactionFees;
	}
	public void setTransactionFees(double transactionFees) {
		this.transactionFees = transactionFees;
	}
	public String getTransactionId() {
		return transactionId;
	}
	public void setTransactionId(String transactionId) {
		this.transactionId = transactionId;
	}
    
    
}