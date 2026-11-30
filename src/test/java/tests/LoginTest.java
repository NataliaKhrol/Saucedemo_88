package tests;

import org.junit.jupiter.api.*;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.openqa.selenium.By;

import static org.junit.jupiter.api.Assertions.*;

@TestMethodOrder(MethodOrderer.OrderAnnotation.class)
public class LoginTest extends BaseTest {
    @ParameterizedTest(name = "Проверка входа: логин {0} и пароль {1}")
    @Order(1)
    @CsvSource({
            "locked_out_user, secret_sauce, 'Epic sadface: Sorry, this user has been locked out.'",
            "Standard_user, secret_sauce, 'Epic sadface: Username and password do not match any user in this service'",
            "standard_user, '', 'Epic sadface: Password is required'",
            " '', secret_sauce, 'Epic sadface: Username is required'"
    })
    public void loginUserLogin(String username, String password, String expectedError) {
        loginPage.open();
        loginPage.login(username, password);

        assertTrue(loginPage.errorMsgVisible());
        assertEquals(loginPage.getErrorMsgText(), expectedError);
    }

    //@Test

    @Order(2)
    @RepeatedTest(1)
    @Tag("Firth")
    //  @Disabled
    // @DisplayName("Проверка авторизации с корректными данными")
    public void correctLogin() throws InterruptedException {
        loginPage.open();
        loginPage.login("standard_user", "secret_sauce");

        assertEquals(productsPage.getCurrentUrl(), "https://www.saucedemo.com/inventory.html");
        assertTrue(productsPage.getCurrentUrl().contains("inventory.html"));
        Thread.sleep(4000);
        assertTrue(productsPage.pageTitleVisible());
        assertEquals(productsPage.getTitleText(), "Products");
    }
}
