package com.booksmith.shoppingservice.feign;

import com.booksmith.shoppingservice.dto.PurchaseRequest;
import com.booksmith.shoppingservice.dto.PurchaseResponse;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.PostMapping;

@FeignClient(name = "purchaselog-service", path = "/api/purchase")
public interface PurchaseFeignClient {
    @PostMapping("/create")
    PurchaseResponse createPurchase(PurchaseRequest request);
}