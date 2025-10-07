package com.CG.project.service;

import com.CG.project.model.Inventory;
import com.CG.project.repository.InventoryRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class InventoryService {

    @Autowired
    private InventoryRepository inventoryRepository;

    public Inventory saveInventory(Inventory inventory) {
        return inventoryRepository.save(inventory);
    }

    public List<Inventory> saveAllInventory(List<Inventory> inventoryList) {
        return inventoryRepository.saveAll(inventoryList);
    }

    public List<Inventory> getAllInventory() {
        return inventoryRepository.findAll();
    }

    public Optional<Inventory> getInventoryById(int id) {
        return inventoryRepository.findById(id);
    }

    public List<Inventory> getInventoryByIsbn(String isbn) {
        return inventoryRepository.findByIsbn(isbn);
    }

    public List<Inventory> getInventoryByRanks(int ranks) {
        return inventoryRepository.findByRanks(ranks);
    }

    public List<Inventory> getPurchasedInventory() {
        return inventoryRepository.findByPurchasedTrue();
    }

    public List<Inventory> getAvailableInventoryByIsbn(String isbn) {
        return inventoryRepository.findAvailableInventoryByIsbn(isbn);
    }

    public List<Inventory> getAvailableInventory() {
        return inventoryRepository.findByPurchasedFalse();
    }

    public boolean updateInventoryStatus(Integer inventoryId, Integer ranks) {
        Optional<Inventory> inventoryOpt = inventoryRepository.findById(inventoryId);

        if (inventoryOpt.isPresent()) {
            Inventory inventory = inventoryOpt.get();

            inventory.setRanks(ranks);

            inventoryRepository.save(inventory);
            return true;
        }
        return false;
    }

    public boolean existsByDetails(Inventory inventory) {
        return inventoryRepository.existsByIsbnAndRanks(
                inventory.getIsbn(),
                inventory.getRanks()
        );
    }
}