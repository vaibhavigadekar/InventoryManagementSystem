package com.inventory.collection;

import java.util.*;
import com.inventory.model.Product;

public class InventoryManager {

    // HashSet → unique products
    private HashSet<Product> productSet = new HashSet<>();

    // TreeSet → sorted products
    private TreeSet<Product> sortedProducts = new TreeSet<>();

    // LinkedList → history
    private LinkedList<String> history = new LinkedList<>();

    public void addProduct(Product p) {
        productSet.add(p);
        sortedProducts.add(p);
        history.add("Added: " + p.getName());
    }

    public void showProducts() {
        for(Product p : sortedProducts) {
            p.display();
        }
    }

    public void showHistory() {
        for(String h : history) {
            System.out.println(h);
        }
    }
}
