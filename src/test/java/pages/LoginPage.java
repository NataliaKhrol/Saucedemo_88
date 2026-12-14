package pages;

import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import user.User;

/**
 * Страница авторизации
 */

public class LoginPage extends BasePage {
    private final By loginInput = By.cssSelector("#user-name");
    private final By passwordInput = By.id("password");
    private final By submitBtn = By.name("login-button");
    private final By error = By.cssSelector(String.format(DATA_TEST_PATTERN, "error-button"));
    private final By errorText = By.tagName("h3");

    public LoginPage(WebDriver driver) {
        super(driver);
    }

    @Step("Открываем нужную страницу")
    public void open() {
        driver.get(BASE_URL);
    }

    @Step("Авторизовываемся под кредами: = {user.email}, {user.password}")
    public void setLoginInput(User user) {
        driver.findElement(loginInput).sendKeys(user.getEmail());

    }
    @Step("Авторизовываемся под кредами: = {user.email}, {user.password}")
    public void setPasswordInput(User user) {
        driver.findElement(passwordInput).sendKeys(user.getPassword());

    }
    @Step("Авторизовываемся под кредами: = {user.email}, {user.password}")
    public void login(User user) {
        driver.findElement(submitBtn).click();
    }

    public void login(String user, String password) {
        driver.findElement(loginInput).sendKeys(user);
        driver.findElement(passwordInput).sendKeys(user);
        driver.findElement(submitBtn).click();
    }

    public void login(String user, int bla) {
        driver.findElement(loginInput).sendKeys(user);
        driver.findElement(submitBtn).click();
    }

      public boolean errorMsgVisible() {
        return driver.findElement(error).isDisplayed();
    }

    public String getErrorMsgText() {
        return driver.findElement(errorText).getText();
    }
}
