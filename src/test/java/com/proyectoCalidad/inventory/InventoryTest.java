package com.proyectoCalidad.inventory;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import static org.junit.jupiter.api.Assertions.*;

class InventoryTest {

    private Inventory inventory;
    private final ByteArrayOutputStream outputStreamCaptor = new ByteArrayOutputStream();
    private final ByteArrayOutputStream errorStreamCaptor = new ByteArrayOutputStream();

    @BeforeEach
    void setUp() {
        inventory = new Inventory();
        outputStreamCaptor.reset();
        errorStreamCaptor.reset();
        System.setOut(new PrintStream(outputStreamCaptor));
        System.setErr(new PrintStream(errorStreamCaptor));
    }

    @Test
    void testProductGetters() {
        Product p = new Product("TestItem", 10, 99.99);
        assertEquals("TestItem", p.getName());
        assertEquals(10, p.getQuantity());
        assertEquals(99.99, p.getPrice());
    }

    @Test
    void testProductToString() {
        Product p = new Product("TestItem", 5, 20.0);
        String result = p.toString();
        assertTrue(result.contains("TestItem"));
        assertTrue(result.contains("5"));
        assertTrue(result.contains("$20,00") || result.contains("$20.00"));
    }

    @Test
    void testAddValidProduct() {
        inventory.addProduct("Teclado", 10, 25.0);
        assertTrue(outputStreamCaptor.toString().contains("Éxito: Producto agregado"));
    }

    @Test
    void testAddDuplicateProduct() {
        inventory.addProduct("Mouse", 5, 10.0);
        errorStreamCaptor.reset();

        inventory.addProduct("Mouse", 2, 10.0);

        assertTrue(errorStreamCaptor.toString().contains("Error: El producto 'Mouse' ya existe"));
    }

    @Test
    void testAddNegativePrice() {
        inventory.addProduct("Pantalla", 5, -100.0);
        assertTrue(errorStreamCaptor.toString().contains("Error al agregar: El precio no puede ser negativo"));
    }

    @Test
    void testAddNegativeQuantity() {
        inventory.addProduct("USB", -1, 10.0);
        assertTrue(errorStreamCaptor.toString().contains("Error al agregar: La cantidad no puede ser negativa"));
    }

    @Test
    void testPrintInventoryWithItems() {
        inventory.addProduct("Laptop", 1, 1000.0);
        outputStreamCaptor.reset();

        inventory.printInventory();

        String output = outputStreamCaptor.toString();
        assertTrue(output.contains("Laptop"));
        assertTrue(output.contains("1000"));
    }

    @Test
    void testPrintEmptyInventory() {
        inventory.printInventory();
        assertTrue(outputStreamCaptor.toString().trim().contains("El inventario está vacío"));
    }

    @Test
    void testMain() {
        Inventory.main(new String[] {});
    }
}