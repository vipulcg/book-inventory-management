package com.CG.project.controller;

import com.CG.project.model.Inventory;
import com.CG.project.service.InventoryService;
import org.springframework.beans.factory.annotation.*;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

@RestController
@RequestMapping("/api/inventory")
public class InventoryController {
	@Autowired
	private InventoryService inventoryService;

    @PostMapping("/post")
    public ResponseEntity<?> addInventory(@RequestBody Inventory inventory){
        try{
            boolean exists = inventoryService.existsByDetails(inventory);
            if(exists){
                Map<String, Object> response = new HashMap<>();
                response.put("code","ADDFAILS");
                response.put("message","Inventory already exist");
                return ResponseEntity.status(HttpStatus.CONFLICT).body(response);
            }
            Inventory savedInventory = inventoryService.saveInventory(inventory);

            Map<String, Object> response = new HashMap<>();
            response.put("code","POSTSUCCESS");
            response.put("message","Inventory added successfully");
            response.put("inventoryId",savedInventory.getInventoryId());

            return ResponseEntity.status(HttpStatus.CREATED).body(response);
        }catch(Exception e){
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(e.getMessage());
        }
    }


    @GetMapping
    public ResponseEntity<?> getAllInventory(){
        try{
            List<Inventory> inventory = inventoryService.getAllInventory();

            Map<String, Object> response = new HashMap<>();
            response.put("code","POSTSUCCESS");
            response.put("message","Inventory Retrieved successfully");
            response.put("count", inventory.size());
            response.put("data",inventory);

            return ResponseEntity.ok(response);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(e.getMessage());
        }
    }

    @GetMapping("/{inventoryId}")
    public ResponseEntity<?> getInventoryById(@PathVariable int inventoryId){
        try{
            Optional<Inventory> inventory = inventoryService.getInventoryById(inventoryId);

            Map<String, Object> response = new HashMap<>();
            response.put("code","POSTSUCCESS");
            response.put("message","Inventory Retrieved successfully");
//            response.put("count", inventory.size());
            response.put("data",inventory);

            return ResponseEntity.ok(response);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(e.getMessage());
        }
    }

    @PutMapping("/update/purchased/{inventoryId}")
    public ResponseEntity<?> updatePurchasedById(@PathVariable int inventoryId){
        try{
            Optional<Inventory> inventoryOpt = inventoryService.getInventoryById(inventoryId);

            if(inventoryOpt.isPresent()){
                Inventory inventory = inventoryOpt.get();
                Boolean currentStatus = inventory.getPurchased();
                inventory.setPurchased(!currentStatus);
                inventoryService.saveInventory(inventory);
                return ResponseEntity.ok("Purchased status updated successfully");
            } else{
                return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Inventory item not found.");
            }
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("Error updating purchased status.");
        }
    }

}
