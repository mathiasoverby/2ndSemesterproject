package dk.sdu.ecommerceprototype.oms;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.Assert.*;

class InventoryTest {
    @Test
    public void testAddStock() {
        Inventory inventory = new Inventory();
        inventory.addStock("Item1", 10);
        assertEquals(10, inventory.getStock("Item1"));
    }

    @Test
    public void testRemoveStock() {
        Inventory inventory = new Inventory();
        inventory.addStock("Item2", 20);
        assertTrue(inventory.removeStock("Item2", 10));
        assertFalse(inventory.removeStock("Item2", 15));
    }

    @Test
    public void testPrintInventory() {
        // It's hard to directly test printInventory, but we can test if it executes without errors
        Inventory inventory = new Inventory();
        inventory.addStock("Item3", 30);
        inventory.printInventory(); // Simply prints the inventory, no assertion
    }

    @Test
    public void testRemoveNonExistentStock() {
        Inventory inventory = new Inventory();
        assertFalse(inventory.removeStock("NonExistentItem", 5));
    }

    @Test
    public void testRemoveInsufficientStock() {
        Inventory inventory = new Inventory();
        inventory.addStock("Item4", 5);
        assertFalse(inventory.removeStock("Item4", 10));
    }

    @Test
    public void testAddStockFailure() {
        Inventory inventory = new Inventory();
        inventory.addStock("Item1", 10);
        assertEquals(5, inventory.getStock("Item1")); // This test should fail because we expect 5 instead of 10
    }

    @Test
    public void testRemoveStockFailure() {
        Inventory inventory = new Inventory();
        inventory.addStock("Item2", 20);
        assertFalse(inventory.removeStock("Item2", 10)); // This test should fail because we expect true instead of false
        assertTrue(inventory.removeStock("Item2", 15)); // This test should fail because we expect false instead of true
    }

    @Test
    public void testPrintInventoryFailure() {
        // It's hard to directly test printInventory, but we can test if it executes without errors
        Inventory inventory = new Inventory();
        inventory.addStock("Item3", 30);
        assertEquals(0, inventory.getStock("Item3")); // This test should fail because the inventory is not printed
    }

    @Test
    public void testRemoveNonExistentStockFailure() {
        Inventory inventory = new Inventory();
        assertTrue(inventory.removeStock("NonExistentItem", 5)); // This test should fail because we expect false instead of true
    }

    @Test
    public void testRemoveInsufficientStockFailure() {
        Inventory inventory = new Inventory();
        inventory.addStock("Item4", 5);
        assertTrue(inventory.removeStock("Item4", 10)); // This test should fail because we expect false instead of true
    }
}