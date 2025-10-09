package com.booksmith.purchaselogservice.Controller;
import java.time.LocalDateTime;
import java.util.List;
import java.util.concurrent.atomic.AtomicLong;

import com.booksmith.purchaselogservice.dto.PurchaseRequest;
import com.booksmith.purchaselogservice.model.PurchaseLog;
import com.booksmith.purchaselogservice.repository.PurchaseLogRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/purchase")
@RequiredArgsConstructor
public class PurchaseController {
    private final PurchaseLogRepository repo;
    private static final AtomicLong GROUP = new AtomicLong(System.currentTimeMillis());

    @PostMapping("/create")
    public ResponseEntity<?> create(@RequestBody PurchaseRequest req){
        long purchaseGroupId = GROUP.incrementAndGet();
        req.getItems().forEach(i -> {
            PurchaseLog pl = PurchaseLog.builder()
                    .userId(req.getUserId())
                    .isbn(i.getIsbn())
                    .title(i.getTitle())
                    .quantity(i.getQuantity())
                    .amount(i.getAmount())
                    .status("COMPLETED")
                    .purchasedAt(LocalDateTime.now())
                    .purchaseGroupId(purchaseGroupId)
                    .build();
            repo.save(pl);
        });
        return ResponseEntity.ok().body(new PurchaseResponse(true, "Purchase recorded", purchaseGroupId));
    }

    @GetMapping("/{userId}")
    public List<PurchaseLog> getByUser(@PathVariable Long userId){ return repo.findByUserId(userId); }

    // simple response class
    public record PurchaseResponse(boolean success, String message, Long purchaseId){}
}