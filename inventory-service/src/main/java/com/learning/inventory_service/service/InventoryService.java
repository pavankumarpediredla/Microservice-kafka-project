package com.learning.inventory_service.service;

import com.learning.inventory_service.entity.Inventory;
import com.learning.inventory_service.repository.InventoryRepository;
import org.springframework.stereotype.Service;

@Service
public class InventoryService {
    private final InventoryRepository inventoryRepository;

    public InventoryService(InventoryRepository inventoryRepository) {
        this.inventoryRepository = inventoryRepository;
    }

    public  void updateInventory(String product){
        Inventory inventory = inventoryRepository.findByProduct(product)
                .orElseThrow(() ->
                        new RuntimeException("Product Not Found"));

        if(inventory.getQuantity() == 0){
            throw new RuntimeException("Out of Stock");
        }

        inventory.setQuantity(inventory.getQuantity() -1);

        inventoryRepository.save(inventory);

        System.out.println("Remaining quantity : "+inventory.getQuantity());
    }
}
