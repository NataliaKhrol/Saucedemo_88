package tests;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class ProductsTest extends BaseTest {
    List<String> goodsList =
            List.of("Sauce Labs Bike Light",
                    "Sauce Labs Fleece Jacket",
                    "Test.allTheThings() T-Shirt (Red)");

    @BeforeEach
    public void loginUser() {
        loginPage.open();
        loginPage.login("standard_user", "secret_sauce");
    }

    @Test
    @DisplayName("Добавление 1 товара в корзину")
    @Tag("Positive")
    public void addOneProductToCart() throws InterruptedException {
        productsPage.addProductToCart("Sauce Labs Bike Light");
        Thread.sleep(3000);
        assertTrue(productsPage.cartCounterIsVisible());
        assertEquals(productsPage.checkCounterColor(), "rgba(226, 35, 26, 1)");
        assertEquals(1, productsPage.getCartCounterValue(), "Счетчик добавленных товаров в корзину работает некорректно");
    }

    @Test
    @DisplayName("Добавление 3 товаров в корзину")
    @Tag("Positive")
    public void addTwoProductsToCart() throws InterruptedException {
        for (String goods : goodsList) {
            productsPage.addProductToCart(goods);
        }
        Thread.sleep(3000);
        assertTrue(productsPage.cartCounterIsVisible());
        assertEquals(goodsList.size(), productsPage.getCartCounterValue(), "Счетчик добавленных товаров в корзину работает некорректно");

        assertTrue(cartPage.getProductsNames().equals(goodsList));
        assertTrue(cartPage.getProductsNames().contains("Sauce Labs Flfffkeece Jacket"));
    }
}
