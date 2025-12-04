//package com.va.week10.entity;
//
//import org.springframework.data.annotation.Id;
//import org.springframework.data.mongodb.core.mapping.Document;
//
//import lombok.Builder;
//
//@Document(collection = "account_transactions")
//@Builder
//
//public class AccountTransaction {
//	
//	 @Id
//	    private String id;
//
//	    private String accountNo;
//	    private String transactionDate;
//	    private String transactionTime;
//
//	    private long quantityOrVolume;
//	    private double price;
//	    private String tickerSymbol;
//
//	    private String status;  // RESERVED / COMPLETED
//
//		public String getId() {
//			return id;
//		}
//
//		public void setId(String id) {
//			this.id = id;
//		}
//
//		public String getAccountNo() {
//			return accountNo;
//		}
//
//		public void setAccountNo(String accountNo) {
//			this.accountNo = accountNo;
//		}
//
//		public String getTransactionDate() {
//			return transactionDate;
//		}
//
//		public void setTransactionDate(String transactionDate) {
//			this.transactionDate = transactionDate;
//		}
//
//		public String getTransactionTime() {
//			return transactionTime;
//		}
//
//		public void setTransactionTime(String transactionTime) {
//			this.transactionTime = transactionTime;
//		}
//
//		public long getQuantityOrVolume() {
//			return quantityOrVolume;
//		}
//
//		public void setQuantityOrVolume(long quantityOrVolume) {
//			this.quantityOrVolume = quantityOrVolume;
//		}
//
//		public double getPrice() {
//			return price;
//		}
//
//		public void setPrice(double price) {
//			this.price = price;
//		}
//
//		public String getTickerSymbol() {
//			return tickerSymbol;
//		}
//
//		public void setTickerSymbol(String tickerSymbol) {
//			this.tickerSymbol = tickerSymbol;
//		}
//
//		public String getStatus() {
//			return status;
//		}
//
//		public void setStatus(String status) {
//			this.status = status;
//		}
//
//		public AccountTransaction(String id, String accountNo, String transactionDate, String transactionTime,
//				long quantityOrVolume, double price, String tickerSymbol, String status) {
//			super();
//			this.id = id;
//			this.accountNo = accountNo;
//			this.transactionDate = transactionDate;
//			this.transactionTime = transactionTime;
//			this.quantityOrVolume = quantityOrVolume;
//			this.price = price;
//			this.tickerSymbol = tickerSymbol;
//			this.status = status;
//		}
//
//		public AccountTransaction() {
//			super();
//			// TODO Auto-generated constructor stub
//		}
//
//	    
//	    
//	    
//	    
//}
