package com.proyectoCalidad.inventory;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class Inventory {

    private List<Product> products;

    public Inventory() {
        this.products = new ArrayList<>();
    }

    public void addProduct(String name, int quantity, double price) {

        if (findProductByName(name).isPresent()) {
            System.err.println("Error: El producto '" + name + "' ya existe.");
            return;
        }

        try {

            Product newProduct = new Product(name, quantity, price);
            products.add(newProduct);
            System.out.println("Éxito: Producto agregado.");
        } catch (IllegalArgumentException e) {
            System.err.println("Error al agregar: " + e.getMessage());
        }
    }

    private Optional<Product> findProductByName(String name) {
        return products.stream()
                .filter(p -> p.getName().equalsIgnoreCase(name))
                .findFirst();
    }

    public void printInventory() {
        if (products.isEmpty()) {
            System.out.println("El inventario está vacío.");
            return;
        }

        for (Product p : products) {
            System.out.println(p);
        }
    }

    public static void main(String[] args) {
        Inventory inv = new Inventory();

        System.out.println("--- Prueba 1: Agregar correcto ---");
        inv.addProduct("Laptop", 5, 1000.0);

        System.out.println("\n--- Prueba 2: Error precio negativo ---");
        inv.addProduct("Mouse", 10, -20.0);

        System.out.println("\n--- Prueba 3: Error duplicado ---");
        inv.addProduct("Laptop", 2, 500.0);

        System.out.println("\n--- Inventario Final ---");
        inv.printInventory();
    }
}