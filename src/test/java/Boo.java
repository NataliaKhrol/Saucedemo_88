import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.Dimension;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

import static org.junit.jupiter.api.Assertions.*;

public class Boo {

        private WebDriver driver;
        private WebDriverWait wait;
        private Actions actions;

        private WebElement section(String sectionId) {
            WebElement section = wait.until(
                    ExpectedConditions.visibilityOfElementLocated(By.id(sectionId))
            );
            actions.scrollToElement(section).perform();
            return section;
        }

        @BeforeEach
        void setUp() {
            driver = new ChromeDriver();
            wait = new WebDriverWait(driver, Duration.ofSeconds(10));
            actions = new Actions(driver);
            driver.get("https://www.sreenidhirajakrishnan.com/practice");
            driver.manage().window().maximize();
        }

        @AfterEach
        void tearDown() {
            if (driver != null) {
                driver.quit();
            }
        }

        @Test
        public void dragAndDropTest() {
            WebElement section = section("section-13");

            WebElement dragElement = section.findElement(By.id("drag-source"));
            WebElement dropZone = section.findElement(By.id("drop-zone"));
            WebElement dropResult = section.findElement(By.cssSelector("[data-testid='drop-result']"));

            actions.moveToElement(dragElement)
                    .clickAndHold()
                    .moveToElement(dropZone)
                    .release()
                    .perform();

            String resultText = dropResult.getText().trim();
            assertTrue(resultText.contains("Item dropped successfully"));
            assertNotEquals("Nothing dropped", resultText);
        }

        @Test
        public void hoverMenuTest() {
            WebElement section = section("section-14");

            WebElement hoverMenu = section.findElement(By.id("hover-menu-trigger"));

            By submenuLocator = By.cssSelector("#section-14 [data-testid='submenu-item-2']");
            assertTrue(wait.until(ExpectedConditions.invisibilityOfElementLocated(submenuLocator)));

            actions.moveToElement(hoverMenu).perform();

            WebElement submenuItem = wait.until(ExpectedConditions.visibilityOfElementLocated(submenuLocator));

            assertTrue(submenuItem.isDisplayed());

            actions.moveToElement(submenuItem)
                    .click()
                    .perform();
        }

        @Test
        public void tooltipTest() {
            WebElement section = section("section-15");

            WebElement tooltipTrigger = section.findElement(By.id("tooltip-trigger"));

            By tooltipLocator = By.cssSelector("#section-15 [data-testid='tooltip-bubble']");
            assertTrue(wait.until(ExpectedConditions.invisibilityOfElementLocated(tooltipLocator)));

            actions.moveToElement(tooltipTrigger).perform();

            WebElement tooltipItem = wait.until(ExpectedConditions.visibilityOfElementLocated(tooltipLocator));

            assertTrue(tooltipItem.isDisplayed());
            assertEquals("This is the tooltip text", tooltipItem.getText().trim());
        }

        @Test
        public void resizeTest() {
            WebElement section = section("section-29");

            WebElement resizableBox = section.findElement(By.id("resizable-box"));
            Dimension initialSize = resizableBox.getSize();
            int initialWidth = initialSize.getWidth();
            int initialHeight = initialSize.getHeight();

            WebElement resizeBox = driver.findElement(By.cssSelector("#resizable-box"));
            Dimension originalSize = resizeBox.getSize();

            int width = originalSize.getWidth();
            int height = originalSize.getHeight();

            actions.moveToElement(resizeBox, width / 2 - 5, height / 2 - 5).
                    clickAndHold().
                    moveByOffset(120, 80).
                    release().perform();

            Dimension updatedSize = resizableBox.getSize();
            assertTrue(updatedSize.getWidth() > initialWidth);
            assertTrue(updatedSize.getHeight() > initialHeight);
        }

        @Test
        public void seleniumDragAndDropTest() {
            WebElement section = section("section-13");

            WebElement dragElement = section.findElement(By.id("drag-source"));
            WebElement dropZone = section.findElement(By.id("drop-zone"));
            WebElement dropResult = section.findElement(By.cssSelector("[data-testid='drop-result']"));

            actions.dragAndDrop(dragElement, dropZone)
                    .perform();

            String resultText = dropResult.getText().trim();
            assertTrue(resultText.contains("Item dropped successfully"));
        }
    /* Выводы при сравнении двух способов dragAndDrop теста:

    - Готовый метод actions.dragAndDrop на мой взгляд более лаконичный и читаемый
    - Если говорить о контроле, то при использовании цепочки его больше, так как
    можно добавить паузы между действиями или, например, проверить как тест
    отработает если не довести элемент до середины зоны
    - В моем браузере обе версии сработали стабильно, падений не было

     */
    }


