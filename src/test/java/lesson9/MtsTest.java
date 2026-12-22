package lesson9;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class MtsTest extends BaseTest {

    private final By regionButton = By.xpath(
            "//*[text()='Да, верно' or text()='ДА, ВЕРНО']");
    private final By cookiesButton = By.xpath(
            "//div[contains(@class,'accept-cookies-popup')]//*[normalize-space()='Принять' or normalize-space()='ПРИНЯТЬ']");
    private final By cookiesPopup = By.className(
            "accept-cookies-popup");
    private final By blockTitle = By.className(
            "mm-web-categories__title");
    private final By serviceIcons = By.xpath(
            "//section[.//span[text()='Самое нужное']]//img");
    private final By esimCard = By.xpath(
            "//section[.//span[text()='Самое нужное']]//a[@href='/personal/sim-to-esim-page']");
    private final By searchButton = By.className(
            "header-search__btn");
    private final By searchInput = By.cssSelector(
            "textarea#mm-web-search-modal-header-input");
    private final By searchResult = By.xpath(
            "//*[text()='Безлимит на такси за границей']");

    @BeforeEach
    void openPage() {
        driver.get("https://moskva.mts.ru/personal");
        closePopup(regionButton);

        wait.until(ExpectedConditions.elementToBeClickable(cookiesButton)).click();
        wait.until(ExpectedConditions.invisibilityOfElementLocated(cookiesPopup));
    }

    private void closePopup(By locator) {
        try {
            wait.until(ExpectedConditions.elementToBeClickable(locator)).click();
        } catch (TimeoutException ignored) {
        }
    }

    @Test
    void checkBlockTitle() {
        WebElement title = wait.until(
                ExpectedConditions.visibilityOfElementLocated(blockTitle));

        assertEquals("Самое нужное", title.getText());
    }

    @Test
    void testServiceIcons() {
        driver.get("https://moskva.mts.ru/personal");
        List<WebElement> icons = driver.findElements(serviceIcons);

        assertEquals(6, icons.size());

        for (WebElement icon : icons) {
            assertTrue(icon.isDisplayed());
        }
    }

    @Test
    void testEsimNavigation() {
        driver.get("https://moskva.mts.ru/personal");
        String mainWindow = driver.getWindowHandle();

        wait.until(ExpectedConditions.elementToBeClickable(esimCard)).click();
        wait.until(ExpectedConditions.numberOfWindowsToBe(2));

        for (String window : driver.getWindowHandles()) {
            if (!window.equals(mainWindow)) {
                driver.switchTo().window(window);
            }
        }

        wait.until(ExpectedConditions.urlContains("/personal/sim-to-esim-page"));
        assertTrue(driver.getCurrentUrl().contains("/personal/sim-to-esim-page"));
    }

    @Test
    void testSearchService() {
        wait.until(ExpectedConditions.elementToBeClickable(searchButton)).click();

        WebElement input = wait.until(
                ExpectedConditions.elementToBeClickable(searchInput));
        input.click();
        input.sendKeys("Безлимиты");

        WebElement result = wait.until(
                ExpectedConditions.visibilityOfElementLocated(searchResult));

        assertTrue(result.isDisplayed());
    }
}
