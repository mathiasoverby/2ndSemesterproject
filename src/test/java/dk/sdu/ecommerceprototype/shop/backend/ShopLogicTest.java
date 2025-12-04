package dk.sdu.ecommerceprototype.shop.backend;

import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import dk.sdu.ecommerceprototype.pim.Product;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class ShopLogicTest {

    private final ShopLogic shopLogic = ShopLogic.getInstance();

    private Product product;

    @BeforeEach
    public void setUp() {
        product = new Product(
                1,
                "UltraView 4K Monitor",
                "Delivers stunning ultra HD picture quality for work or play.",
                "Monitors",
                1499.99,
                1);
    }

    @Test
    public void testAddToBasket() {
        shopLogic.addToBasket(product);
        List<Product> basketContents = shopLogic.getBasketContents();
        assertTrue(basketContents.contains(product));
    }

    @Test
    public void testDeleteFromBasket() {
        shopLogic.deleteFromBasket(product);
        List<Product> basketContents = shopLogic.getBasketContents();
        assertFalse(basketContents.contains(product));
    }
}