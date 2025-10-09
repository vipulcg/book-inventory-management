package com.booksmith.shoppingservice.controller;
import com.booksmith.shoppingservice.dto.CartItemDTO;
import com.booksmith.shoppingservice.dto.PurchaseRequest;
import com.booksmith.shoppingservice.dto.PurchaseResponse;
import com.booksmith.shoppingservice.feign.PurchaseFeignClient;
import com.booksmith.shoppingservice.model.CartItem;
import com.booksmith.shoppingservice.service.CartService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/cart")
@RequiredArgsConstructor
@Validated
public class CartController {
    private final CartService cartService;
    private final PurchaseFeignClient purchaseFeign;

    @PostMapping("/add")
    public ResponseEntity<CartItem> addToCart(@RequestBody @Validated CartItemDTO dto){
        CartItem saved = cartService.addToCart(dto);
        return ResponseEntity.status(201).body(saved);
    }

    @GetMapping("/{userId}")
    public ResponseEntity<List<CartItem>> getCart(@PathVariable Long userId){
        return ResponseEntity.ok(cartService.getCart(userId));
    }

    @PutMapping("/update/quantity/{userId}/{isbn}")
    public ResponseEntity<CartItem> updateQty(@PathVariable Long userId, @PathVariable String isbn,
                                              @RequestParam int qty){
        return ResponseEntity.ok(cartService.updateQuantity(userId, isbn, qty));
    }

    @DeleteMapping("/remove/{userId}/{isbn}")
    public ResponseEntity<Void> removeItem(@PathVariable Long userId, @PathVariable String isbn){
        cartService.removeItem(userId, isbn);
        return ResponseEntity.noContent().build();
    }

    @PostMapping("/checkout/{userId}")
    public ResponseEntity<PurchaseResponse> checkout(@PathVariable Long userId){
        PurchaseRequest req = cartService.buildPurchaseRequest(userId);
        PurchaseResponse resp = purchaseFeign.createPurchase(req);
        if (resp.isSuccess()) cartService.clearCart(userId);

        return ResponseEntity.ok(resp);
    }
}