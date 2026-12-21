package pages;

import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class ProductsPage extends BasePage {
    private static final String ADD_TO_CART =
            "//*[text()='%s']//ancestor::div[@class='inventory_item']//child::button[text()='Add to cart']";
    private final By title = By.cssSelector(DATA_TEST_PATTERN.formatted("title"));
    private final By productAddedCartLocator =
            By.cssSelector(DATA_TEST_PATTERN.formatted("add-to-cart-sauce-labs-bike-light"));
    private final By cartCountLocator = By.cssSelector(DATA_TEST_PATTERN.formatted("shopping-cart-badge"));
    private final By cartLink = By.cssSelector(DATA_TEST_PATTERN.formatted("shopping-cart-link"));

    public ProductsPage(WebDriver driver) {
        super(driver);
    }

    public boolean pageTitleVisible() {
        return driver.findElement(title).isDisplayed();
    }

    public String getTitleText() {
        return driver.findElement(title).getText();
    }

    public String getCurrentUrl() {
        return driver.getCurrentUrl();
    }

    @Step("Добавляем товары в корзину")
    public void addProductToCart(String goodsName) {
        By addToCartButton = By.xpath(ADD_TO_CART.formatted(goodsName));
        driver.findElement(addToCartButton).click();
    }

    public int getCartCounterValue() {
        return Integer.parseInt(driver.findElement(cartCountLocator).getText());
    }

    public String checkCounterColor() {
        return driver.findElement(cartCountLocator).getCssValue("background-color");
    }

    public boolean cartCounterIsVisible() {
        return driver.findElement(cartCountLocator).isDisplayed();
    }

    public void switchToCart() {
        driver.findElement(cartLink).click();
    }
}
