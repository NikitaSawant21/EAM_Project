//package com.va.week10.entity;
//
//import org.springframework.data.annotation.Id;
//import org.springframework.data.mongodb.core.mapping.Document;
//
//import lombok.AllArgsConstructor;
//import lombok.Builder;
//import lombok.Data;
//import lombok.NoArgsConstructor;
//
//
//@Document(collection = "fees")
//@Data
//@NoArgsConstructor
//@AllArgsConstructor
//@Builder
//public class Fees {
//	
//	@Id
//    private String id;
//
//    private double exchangeFees;
//    private double transactionFees;
//    private String transactionId;
//    private double totalFees;
//	public Fees() {
//		super();
//		// TODO Auto-generated constructor stub
//	}
//	public Fees(String id, double exchangeFees, double transactionFees, String transactionId, double totalFees) {
//		super();
//		this.id = id;
//		this.exchangeFees = exchangeFees;
//		this.transactionFees = transactionFees;
//		this.transactionId = transactionId;
//		this.totalFees = totalFees;
//	}
//	public String getId() {
//		return id;
//	}
//	public void setId(String id) {
//		this.id = id;
//	}
//	public double getExchangeFees() {
//		return exchangeFees;
//	}
//	public void setExchangeFees(double exchangeFees) {
//		this.exchangeFees = exchangeFees;
//	}
//	public double getTransactionFees() {
//		return transactionFees;
//	}
//	public void setTransactionFees(double transactionFees) {
//		this.transactionFees = transactionFees;
//	}
//	public String getTransactionId() {
//		return transactionId;
//	}
//	public void setTransactionId(String transactionId) {
//		this.transactionId = transactionId;
//	}
//	public double getTotalFees() {
//		return totalFees;
//	}
//	public void setTotalFees(double totalFees) {
//		this.totalFees = totalFees;
//	}
//    
//	
//    
//    
//
//}
