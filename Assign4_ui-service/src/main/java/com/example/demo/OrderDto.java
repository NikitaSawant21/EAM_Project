package com.example.demo;



import lombok.Data;
import java.math.BigDecimal;

@Data
public class OrderDto {
    private String stockName;
    private String tickerSymbol;
    private BigDecimal quotePrice;
    private BigDecimal previousClosePrice;
    private BigDecimal openPrice;
    private BigDecimal bid;
    private BigDecimal ask;
    private long volume;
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
    
    
    
}

