//package com.va.week10.service;
//
//import java.util.UUID;
//
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.stereotype.Service;
//
//import com.va.week10.entity.MarketOrder;
//import com.va.week10.repository.MarketOrderRepository;
//
//import lombok.RequiredArgsConstructor;
//
//@Service
//@RequiredArgsConstructor
//public class MarketServiceImpl  implements MarketService  {
//	
//	@Autowired
//	MarketOrderRepository repository;
//
//	 @Override
//	    public MarketOrder placeMarketOrder(MarketOrder req) {
//
//	        MarketOrder mo = new MarketOrder();
//	        mo.setId(UUID.randomUUID().toString());
//	        mo.setTickerSymbol(req.getTickerSymbol());
//	        mo.setStockName(req.getStockName());
//	        mo.setQuotePrice(req.getQuotePrice());
//	        mo.setOpenPrice(req.getOpenPrice());
//	        mo.setClosePrice(req.getClosePrice());
//	        mo.setVolume(req.getVolume());
//	        mo.setBid(req.getBid());
//	        mo.setAsk(req.getAsk());
//	        mo.setExchange(req.getExchange());
//	        mo.setStatus("SENT_TO_EXCHANGE");
//
//	        return repository.save(mo);
//
//	 }
//}
