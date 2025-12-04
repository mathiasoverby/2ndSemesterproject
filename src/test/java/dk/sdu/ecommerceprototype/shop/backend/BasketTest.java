package dk.sdu.ecommerceprototype.shop.backend;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import dk.sdu.ecommerceprototype.pim.Product;
import java.util.HashMap;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class BasketTest {

    private Basket basket = new Basket();

    private Product product1;
    private Product product2;
    private Product product3;

    @BeforeEach
    public void setUp() {
        product1 = new Product(
                1,
                "UltraView 4K Monitor",
                "Delivers stunning ultra HD picture quality for work or play.",
                "Monitors",
                1499.99,
                1);
        product2 = new Product(
                1,
                "UltraView 4K Monitor",
                "Delivers stunning ultra HD picture quality for work or play.",
                "Monitors",
                1499.99,
                1);
        product3 = new Product(
                2,
                "Quantum Wireless Mouse",
                "Precision pointing and clicking for productivity and gaming.",
                "Computer",
                199.99,
                1);
    }

    @Test
    public void testCalculateTotalPrice() {
        basket.addToBasket(product1);
        basket.addToBasket(product2);
        assertEquals(2999.98, basket.getTotalPrice());
    }

    @Test
    public void testCalculateTotalPriceWithSales() {
        basket.addToBasket(product3);
        assertEquals(179.99, basket.getTotalPrice());
    }

    @Test
    public void testChangeQuantityOfProduct() {
        basket.addToBasket(product1);
        basket.addToBasket(product1);
        assertEquals(2, basket.getQuantityOfProduct(product1));
    }
}