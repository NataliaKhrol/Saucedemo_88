package tests;

import io.qameta.allure.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static user.UserFactory.withAdminPermission;

@Epic("ЛИчный кабинет поль")
@Feature("Управле")
@Story("")
@Owner("Khrol Natalia @Chat")
public class ProductsTest extends BaseTest {
    List<String> goodsList =
            List.of("Sauce Labs Bike Light",
                    "Sauce Labs Fleece Jacket",
                    "Test.allTheThings() T-Shirt (Red)");

    @BeforeEach
    public void loginUser() {
        loginPage.open();
        loginPage.login(withAdminPermission());
    }

    @TmsLink("Sauce_7")
    @Issue("Saucedemo_88")
    @Severity(SeverityLevel.BLOCKER)
    @Test
    @DisplayName("Добавление 1 товара в корзину")
    @Tag("Positive")
    public void addOneProductToCart() throws InterruptedException {
        System.out.println("Products add thread: " + Thread.currentThread().getId());

        productsPage.addProductToCart("Sauce Labs Bike Light");
        Thread.sleep(3000);

        assertTrue(productsPage.cartCounterIsVisible());
        assertEquals(productsPage.checkCounterColor(), "rgba(226, 35, 26, 1)");
        assertEquals(1, productsPage.getCartCounterValue(), "Счетчик добавленных товаров в корзину работает некорректно");
    }

    @TmsLink("Sauce_7")
    @Issue("Saucedemo_88")
    @Severity(SeverityLevel.BLOCKER)
    @Test
    @DisplayName("Добавление 3 товаров в корзину")
    @Tag("Positive")
    public void addTwoProductsToCart() throws InterruptedException {
        System.out.println("Products cart thread: " + Thread.currentThread().getId());

        for (String goods : goodsList) {
            productsPage.addProductToCart(goods);
        }
        Thread.sleep(3000);
        assertTrue(productsPage.cartCounterIsVisible());
        assertEquals(goodsList.size(), productsPage.getCartCounterValue(), "Счетчик добавленных товаров в корзину работает некорректно");

        productsPage.switchToCart();
        assertTrue(cartPage.getProductsNames().equals(goodsList));
        assertTrue(cartPage.getProductsNames().contains("Sauce Labsдд Fleece Jacket"), "Название товара не совпадает");
    }
}
