package com.va.week10.entity;

import java.math.BigDecimal;
import java.time.Instant;


public class Order {
	
	private String id;

    private String stockName;
    private String tickerSymbol;

    private BigDecimal quotePrice;
    private BigDecimal previousClosePrice;
    private BigDecimal openPrice;
    private BigDecimal bid;
    private BigDecimal ask;
    private long volume;
    private String status;
	public String getId() {
		return id;
	}
	public void setId(String id) {
		this.id = id;
	}
	public String getStockName() {
		return stockName;
	}
	public void setStockName(String stockName) {
		this.stockName = stockName;
	}
	public String getTickerSymbol() {
		return tickerSymbol;
	}
	public void setTickerSymbol(String tickerSymbol) {
		this.tickerSymbol = tickerSymbol;
	}
	public BigDecimal getQuotePrice() {
		return quotePrice;
	}
	public void setQuotePrice(BigDecimal quotePrice) {
		this.quotePrice = quotePrice;
	}
	public BigDecimal getPreviousClosePrice() {
		return previousClosePrice;
	}
	public void setPreviousClosePrice(BigDecimal previousClosePrice) {
		this.previousClosePrice = previousClosePrice;
	}
	public BigDecimal getOpenPrice() {
		return openPrice;
	}
	public void setOpenPrice(BigDecimal openPrice) {
		this.openPrice = openPrice;
	}
	public BigDecimal getBid() {
		return bid;
	}
	public void setBid(BigDecimal bid) {
		this.bid = bid;
	}
	public BigDecimal getAsk() {
		return ask;
	}
	public void setAsk(BigDecimal ask) {
		this.ask = ask;
	}
	public long getVolume() {
		return volume;
	}
	public void setVolume(long volume) {
		this.volume = volume;
	}
	public String getStatus() {
		return status;
	}
	public void setStatus(String status) {
		this.status = status;
	}

	public Order(String id, String stockName, String tickerSymbol, BigDecimal quotePrice, BigDecimal previousClosePrice,
			BigDecimal openPrice, BigDecimal bid, BigDecimal ask, long volume, String status) {
		super();
		this.id = id;
		this.stockName = stockName;
		this.tickerSymbol = tickerSymbol;
		this.quotePrice = quotePrice;
		this.previousClosePrice = previousClosePrice;
		this.openPrice = openPrice;
		this.bid = bid;
		this.ask = ask;
		this.volume = volume;
		this.status = status;
		
	}
	public Order() {
		super();
	
	}
    
    
    
    
}
