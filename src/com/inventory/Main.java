package com.inventory;

import com.inventory.model.Product;
import com.inventory.collection.InventoryManager;

public class Main {
    public static void main(String[] args) {

        InventoryManager manager = new InventoryManager();

        Product p1 = new Product(1, "Laptop", 60000);
        Product p2 = new Product(2, "T-Shirt", 800);
        Product p3 = new Product(3, "Book", 500);

        manager.addProduct(p1);
        manager.addProduct(p2);
        manager.addProduct(p3);

        System.out.println("Products:");
        manager.showProducts();

        System.out.println("\nHistory:");
        manager.showHistory();
    }
}