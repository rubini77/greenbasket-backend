package com.hcl.ecommerce.client;



import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.stereotype.Component;
import org.springframework.web.bind.annotation.GetMapping;

import org.springframework.web.bind.annotation.PathVariable;



@FeignClient(name = "STOCK-SERVICE")

public interface StockClient {

    

    @GetMapping("/api/stock/random/{startIndex}")

    int generateRandomStockValue(@PathVariable int startIndex);

}



// Fallback implementation

