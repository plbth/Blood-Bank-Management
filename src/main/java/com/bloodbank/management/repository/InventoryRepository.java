package com.bloodbank.management.repository;

import com.bloodbank.management.entity.Inventory;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface InventoryRepository extends JpaRepository<Inventory, Long> {
    // Inventory search by blood type might be useful
    List<Inventory> findByBloodType(String bloodType);
}
