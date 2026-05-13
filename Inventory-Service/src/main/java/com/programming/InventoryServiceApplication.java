package com.programming;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

import com.programming.model.Inventory;
import com.programming.repository.InventoryRepo;

@SpringBootApplication
public class InventoryServiceApplication {

	public static void main(String[] args) {
		SpringApplication.run(InventoryServiceApplication.class, args);
		
		}
	
	@Bean
	public CommandLineRunner loadData(InventoryRepo inventoryrepo) {
		return args -> {
			Inventory inventory = new Inventory();
			
			inventory.setSkuCode("iphone_13");
			inventory.setQuantity(100);
			
			Inventory inventory1 = new Inventory();
			inventory1.setSkuCode("iphonw_29_red");
			inventory1.setQuantity(19);
			
			inventoryrepo.save(inventory);
			inventoryrepo.save(inventory1);
		};
	}


}
