package com.programming.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.boot.autoconfigure.container.ContainerImageMetadata;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.programming.model.Inventory;

@Repository
public interface InventoryRepo extends JpaRepository<Inventory, Long>{

//	Optional<Inventory> findBySkuCode(String skuCode);

	List<Inventory> findBySkuCodeIn(List<String> skuCode);
}
