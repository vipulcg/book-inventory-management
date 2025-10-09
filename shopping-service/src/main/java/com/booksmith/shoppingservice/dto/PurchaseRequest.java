package com.booksmith.shoppingservice.dto;
import lombok.*;
import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class PurchaseRequest {
    private Long userId;
    private List<PurchaseItem> items;
    private double totalAmount;

    @Data
    @NoArgsConstructor
    @AllArgsConstructor
    public static class PurchaseItem {
        private String isbn;
        private String title;
        private int quantity;
        private double price;
        private double amount;
    }
}