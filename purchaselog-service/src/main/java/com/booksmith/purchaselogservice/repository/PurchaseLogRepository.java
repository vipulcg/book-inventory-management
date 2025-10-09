package com.booksmith.purchaselogservice.repository;

import com.booksmith.purchaselogservice.model.PurchaseLog;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
public interface PurchaseLogRepository extends JpaRepository<PurchaseLog, Long> {
    List<PurchaseLog> findByUserId(Long userId);
}