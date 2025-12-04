//package com.va.week10.controller;
//
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.core.env.Environment;
//import org.springframework.web.bind.annotation.GetMapping;
//import org.springframework.web.bind.annotation.PostMapping;
//import org.springframework.web.bind.annotation.RequestBody;
//import org.springframework.web.bind.annotation.RestController;
//
//import com.va.week10.entity.MarketOrder;
//import com.va.week10.service.MarketService;
//
//@RestController
//public class MarketServiceController {
//	
//	 @Autowired
//	  Environment environment;
//	 
//	 @Autowired
//	 MarketService service;
//	 
//	  @GetMapping("/")
//	  public String health() {
//	    return "I am Ok";
//	  }
//	 
//	  @GetMapping("/backend")
//	  public String backend() {
//	    System.out.println("Inside MyRestController::backend...");
//	 
//	    String serverPort = environment.getProperty("local.server.port");
//	 
//	    System.out.println("Port : " + serverPort);
//	 
//	    return "Hello form Backend!!! " + " Host : localhost " + " :: Port : " + serverPort;
//	    
//
//	    
//	    
//	  }
//	  
//	  
//	  @PostMapping("/api/market/place")
//	    public MarketOrder placeOrder(@RequestBody MarketOrder order) {
//	        return service.placeMarketOrder(order);
//	    }
//
//}
