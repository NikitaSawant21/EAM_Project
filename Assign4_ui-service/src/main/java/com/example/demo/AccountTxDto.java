package com.example.demo;

import lombok.Data;

@Data
public class AccountTxDto {
    private String accountNo;
    private String transactionDate;
    private String transactionTime;
    private long quantityOrVolume;
    private double price;
    private String tickerSymbol;
	public String getAccountNo() {
		return accountNo;
	}
	public void setAccountNo(String accountNo) {
		this.accountNo = accountNo;
	}
	public String getTransactionDate() {
		return transactionDate;
	}
	public void setTransactionDate(String transactionDate) {
		this.transactionDate = transactionDate;
	}
	public String getTransactionTime() {
		return transactionTime;
	}
	public void setTransactionTime(String transactionTime) {
		this.transactionTime = transactionTime;
	}
	public long getQuantityOrVolume() {
		return quantityOrVolume;
	}
	public void setQuantityOrVolume(long quantityOrVolume) {
		this.quantityOrVolume = quantityOrVolume;
	}
	public double getPrice() {
		return price;
	}
	public void setPrice(double price) {
		this.price = price;
	}
	public String getTickerSymbol() {
		return tickerSymbol;
	}
	public void setTickerSymbol(String tickerSymbol) {
		this.tickerSymbol = tickerSymbol;
	}
    
    
    
}

