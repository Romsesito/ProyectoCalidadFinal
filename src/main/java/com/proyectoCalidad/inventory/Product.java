package com.proyectoCalidad.inventory; // Opcional: usa tu propio paquete

/**
 * Representa un producto en el inventario.
 * Soluciona: Encapsulamiento y Nombres Confusos.
 */
public class Product {
    // Nombres descriptivos (Clean Code)
    private String name;
    private int quantity;
    private double price;

    public Product(String name, int quantity, double price) {
        // Validación de datos (Manejo de errores que faltaba)
        if (quantity < 0) {
            throw new IllegalArgumentException("La cantidad no puede ser negativa.");
        }
        if (price < 0) {
            throw new IllegalArgumentException("El precio no puede ser negativo.");
        }
        this.name = name;
        this.quantity = quantity;
        this.price = price;
    }

    // Getters
    public String getName() {
        return name;
    }

    public int getQuantity() {
        return quantity;
    }

    public double getPrice() {
        return price;
    }

    // Método toString para facilitar la impresión (Responsabilidad única de
    // formato)
    @Override
    public String toString() {
        return String.format("Producto: %s | Cantidad: %d | Precio: $%.2f", name, quantity, price);
    }
}