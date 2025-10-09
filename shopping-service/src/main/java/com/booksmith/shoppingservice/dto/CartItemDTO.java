package com.booksmith.shoppingservice.dto;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.*;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class CartItemDTO {
    @NotNull private Long userId;
    @NotBlank private String isbn;
    private String title;
    @Min(1) private int quantity;
    @Min(0) private double price;
}