package com.CG.project.repository;

import com.CG.project.model.Inventory;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;


import java.util.List;

@Repository
public interface InventoryRepository extends JpaRepository<Inventory, Integer> {

	List<Inventory> findByIsbn(String isbn);

	List<Inventory> findByRanks(Integer ranks);

    List<Inventory> findByPurchasedFalse();
    List<Inventory> findByPurchasedTrue();

    List<Inventory> findByInventoryId(Integer inventoryId);

    boolean existsByIsbnAndRanks(String isbn, int ranks);
//    List<Inventory> findByIsbnAndPurchasedFalse(String isbn);
//    List<Inventory> findByRanksAndPurchasedFalse(Integer ranks);
//    List<Inventory> findByLocation(String Location);
//    List<Inventory> findBySupplier(String supplier);
//    List<Inventory> findByConditionCode(Integer conditionCode);

//    boolean existsByIsbn(String isbn);
//    boolean existByIsbnAndPurchasedFalse(String isbn);

    List<Inventory> findAvailableInventoryByIsbn(@Param("isbn") String isbn);

//    Integer findTotalAvailableQuantityByIsbn(@Param("isbn") String isbn);

//    Integer findTotalQuantityByIsbn(@Param("isbn") String isbn);

//    List<Inventory> findBestConditionAvailableByIsbn(@Param("isbn") String isbn);

//    List<String> findAllAvailableIsbns();

//    int increaseQuantity(@Param("inventoryId") Integer inventoryId,@Param("quantity") Integer quantity);
//
//    int decreaseQuantity(@Param("inventoryId") Integer inventoryId,@Param("quantity") Integer quantity);
//
//    int updateStatus(@Param("inventoryId") Integer inventoryId, @Param("status") Integer status);

//    int updatePurchasedStatus(@Param(""))

}
