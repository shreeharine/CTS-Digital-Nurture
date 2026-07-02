package com.product;

import java.util.List;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class ProductManagementApp {

    public static void main(String[] args) {
        SpringApplication.run(ProductManagementApp.class, args);
    }

    @Bean
    public CommandLineRunner run(ProductRepository repository) {
        return (args) -> {
            System.out.println("---- Product Management JPA Example ----");

            // Save products
            repository.save(new Product("Laptop", 75000.00));
            repository.save(new Product("Mouse", 1500.00));
            repository.save(new Product("Keyboard", 2500.00));
            System.out.println("Products saved successfully.");

            // Fetch all products
            List<Product> products = repository.findAll();
            System.out.println("\nAll Products:");
            products.forEach(System.out::println);

            // Fetch by ID
            Product product = repository.findById(1L).orElse(null);
            System.out.println("\nFetched by ID 1: " + product);

            // Delete a product
            repository.deleteById(2L);
            System.out.println("\nProduct with ID 2 deleted.");

            // Fetch all after delete
            System.out.println("\nRemaining Products:");
            repository.findAll().forEach(System.out::println);

            System.out.println("\nProduct Management JPA demo completed successfully.");
        };
    }
}
