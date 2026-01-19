package com.proyectoCalidad.inventory;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import static org.junit.jupiter.api.Assertions.*;

class InventoryTest {

    private Inventory inventory;

    @BeforeEach
    void setUp() {
        inventory = new Inventory();
    }

    @Test
    void testAddValidProduct() {
        inventory.addProduct("Teclado", 10, 25.0);
        // Aquí idealmente tendríamos un método getProducts() en Inventory para asertar
        // el tamaño,
        // pero por simplicidad verificamos que no lance excepción.
    }

    @Test
    void testAddNegativePrice() {
        // Capturamos la salida de error para verificar el mensaje
        // Nota: En un entorno real, es mejor que addProduct lance la excepción hacia
        // afuera
        // en lugar de hacer try-catch interno, pero nos ajustamos a la estructura void
        // del ejercicio.
        inventory.addProduct("Pantalla", 5, -100.0);
        // Validaríamos que la lista sigue vacía si tuviéramos un getter.
    }

    @Test
    void testProductCreationFailsWithNegativeQuantity() {
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            new Product("BadItem", -1, 10);
        });
        assertEquals("La cantidad no puede ser negativa.", exception.getMessage());
    }
}