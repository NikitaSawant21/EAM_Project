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
//@Document(collection = "market_orders")
//@Data
//@NoArgsConstructor
//@AllArgsConstructor
//@Builder
//public class MarketOrder {
//
//    @Id
//    private String id;
//
//    private String tickerSymbol;
//    private String stockName;
//
//    private double quotePrice;
//    private double openPrice;
//    private double closePrice;
//
//    private long volume;
//
//    private double bid;
//    private double ask;
//
//    private String exchange;  // e.g., NYSE, NASDAQ
//
//    private String status;   // SENT / EXECUTED
//
//	public MarketOrder() {
//		super();
//		// TODO Auto-generated constructor stub
//	}
//
//	public MarketOrder(String id, String tickerSymbol, String stockName, double quotePrice, double openPrice,
//			double closePrice, long volume, double bid, double ask, String exchange, String status) {
//		super();
//		this.id = id;
//		this.tickerSymbol = tickerSymbol;
//		this.stockName = stockName;
//		this.quotePrice = quotePrice;
//		this.openPrice = openPrice;
//		this.closePrice = closePrice;
//		this.volume = volume;
//		this.bid = bid;
//		this.ask = ask;
//		this.exchange = exchange;
//		this.status = status;
//	}
//
//	public String getId() {
//		return id;
//	}
//
//	public void setId(String id) {
//		this.id = id;
//	}
//
//	public String getTickerSymbol() {
//		return tickerSymbol;
//	}
//
//	public void setTickerSymbol(String tickerSymbol) {
//		this.tickerSymbol = tickerSymbol;
//	}
//
//	public String getStockName() {
//		return stockName;
//	}
//
//	public void setStockName(String stockName) {
//		this.stockName = stockName;
//	}
//
//	public double getQuotePrice() {
//		return quotePrice;
//	}
//
//	public void setQuotePrice(double quotePrice) {
//		this.quotePrice = quotePrice;
//	}
//
//	public double getOpenPrice() {
//		return openPrice;
//	}
//
//	public void setOpenPrice(double openPrice) {
//		this.openPrice = openPrice;
//	}
//
//	public double getClosePrice() {
//		return closePrice;
//	}
//
//	public void setClosePrice(double closePrice) {
//		this.closePrice = closePrice;
//	}
//
//	public long getVolume() {
//		return volume;
//	}
//
//	public void setVolume(long volume) {
//		this.volume = volume;
//	}
//
//	public double getBid() {
//		return bid;
//	}
//
//	public void setBid(double bid) {
//		this.bid = bid;
//	}
//
//	public double getAsk() {
//		return ask;
//	}
//
//	public void setAsk(double ask) {
//		this.ask = ask;
//	}
//
//	public String getExchange() {
//		return exchange;
//	}
//
//	public void setExchange(String exchange) {
//		this.exchange = exchange;
//	}
//
//	public String getStatus() {
//		return status;
//	}
//
//	public void setStatus(String status) {
//		this.status = status;
//	}
//    
//    
//    
//}