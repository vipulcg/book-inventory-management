package com.booksmith.shoppingservice.service;
import com.booksmith.shoppingservice.dto.CartItemDTO;
import com.booksmith.shoppingservice.dto.PurchaseRequest;
import com.booksmith.shoppingservice.model.CartItem;
import com.booksmith.shoppingservice.repository.CartItemRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class CartService {
    private final CartItemRepository repo;

    public CartItem addToCart(CartItemDTO dto){
        CartItem item = repo.findByUserIdAndIsbn(dto.getUserId(), dto.getIsbn())
                .map(existing -> {
                    existing.setQuantity(existing.getQuantity() + dto.getQuantity());
                    existing.setPrice(dto.getPrice());
                    existing.setTotal(existing.getQuantity() * existing.getPrice());
                    return existing;
                }).orElseGet(() -> {
                    CartItem c = CartItem.builder()
                            .userId(dto.getUserId())
                            .isbn(dto.getIsbn())
                            .title(dto.getTitle())
                            .quantity(dto.getQuantity())
                            .price(dto.getPrice())
                            .total(dto.getQuantity() * dto.getPrice())
                            .build();
                    return c;
                });
        return repo.save(item);
    }

    public List<CartItem> getCart(Long userId){ return repo.findByUserId(userId); }

    public CartItem updateQuantity(Long userId, String isbn, int qty){
        CartItem item = repo.findByUserIdAndIsbn(userId, isbn)
                .orElseThrow(() -> new IllegalArgumentException("Item not found"));
        item.setQuantity(qty);
        item.setTotal(qty * item.getPrice());
        return repo.save(item);
    }

    @Transactional
    public void removeItem(Long userId, String isbn){ repo.deleteByUserIdAndIsbn(userId, isbn); }

    @Transactional
    public void clearCart(Long userId){ repo.deleteByUserId(userId); }

    public PurchaseRequest buildPurchaseRequest(Long userId){
        List<CartItem> items = getCart(userId);
        double total = items.stream().mapToDouble(CartItem::getTotal).sum();
        List<PurchaseRequest.PurchaseItem> prItems = items.stream().map(i ->
                new PurchaseRequest.PurchaseItem(i.getIsbn(), i.getTitle(), i.getQuantity(), i.getPrice(), i.getTotal())
        ).collect(Collectors.toList());
        return PurchaseRequest.builder().userId(userId).items(prItems).totalAmount(total).build();
    }
}