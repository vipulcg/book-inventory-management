package com.booksmith.purchaselogservice.model;

import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDateTime;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class PurchaseLog {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private Long userId;
    private String isbn;
    private String title;
    private int quantity;
    private double amount;
    private String status; // PENDING, COMPLETED
    private LocalDateTime purchasedAt;
    private Long purchaseGroupId; // group id linking multiple items in one purchase
}