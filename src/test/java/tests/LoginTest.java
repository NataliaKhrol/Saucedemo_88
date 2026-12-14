package tests;

import org.assertj.core.api.SoftAssertions;
import org.junit.jupiter.api.*;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import static enums.TitleNaming.PRODUCTS;
import static org.junit.jupiter.api.Assertions.*;
import static user.UserFactory.withAdminPermission;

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

   /* static Stream<Arguments> incorrectData() {
        User standardUser = UserFactory.withAdminPermission();

        return Stream.of(
                Arguments.of(
                        UserFactory.withLockedUserPermission(),
                        "Epic sadface: Sorry, this user has been locked out."
                ),
                Arguments.of(
                        new User("", standardUser.getPassword()),
                        "Epic sadface: Username is required"
                ),
                Arguments.of(
                        new User(standardUser.getEmail(), ""),
                        "Epic sadface: Password is required"
                ),
                Arguments.of(
                        new User("", ""),
                        "Epic sadface: Username is required"
                ),
                Arguments.of(
                        new User("test@gmail.com", standardUser.getPassword()),
                        "Epic sadface: Username and password do not match any user in this service"
                ),
                Arguments.of(
                        new User(standardUser.getEmail(), "qwerty123"),
                        "Epic sadface: Username and password do not match any user in this service"
                )
        );
    }*/
    public void loginUserLogin(String username, String password, String expectedError) {
        System.out.println("Login incorrect thread: " + Thread.currentThread().getId());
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
    @DisplayName("Проверка авторизации с корректными данными")
    public void correctLogin() throws InterruptedException {
        System.out.println("Login correct thread: " + Thread.currentThread().getId());

        SoftAssertions softly = new SoftAssertions();

        loginPage.open();
        loginPage.login(withAdminPermission());

        softly.assertThat(productsPage.getCurrentUrl()).isEqualTo("https://www.saucedemo.com/inventory.html");
        assertTrue(productsPage.getCurrentUrl().contains("inventory.htmlll"));
        Thread.sleep(4000);

        softly.assertThat(productsPage.pageTitleVisible()).isTrue();

        // assertTrue(productsPage.pageTitleVisible());
        assertEquals(PRODUCTS.getDisplayName(), productsPage.getTitleText(), "Заголовок страницы не соответствует");
        softly.assertAll();
    }
}
