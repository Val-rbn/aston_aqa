package lesson10.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.util.List;

public class MtsHomePage {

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

    private final WebDriver driver;
    private final WebDriverWait wait;

    public MtsHomePage(WebDriver driver, WebDriverWait wait) {
        this.driver = driver;
        this.wait = wait;
    }

    public void openPage() {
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

    public String getBlockTitle() {
        return wait.until(
                ExpectedConditions.visibilityOfElementLocated(blockTitle)).getText();
    }

    public List<WebElement> getServiceIcons() {
        return wait.until(
                ExpectedConditions.visibilityOfAllElementsLocatedBy(serviceIcons));
    }

    public void clickEsimCard() {
        String mainWindow = driver.getWindowHandle();

        wait.until(ExpectedConditions.elementToBeClickable(esimCard)).click();
        wait.until(ExpectedConditions.numberOfWindowsToBe(2));

        for (String window : driver.getWindowHandles()) {
            if (!window.equals(mainWindow)) {
                driver.switchTo().window(window);
            }
        }

        wait.until(ExpectedConditions.urlContains("/personal/sim-to-esim-page"));
    }

    public String getCurrentUrl() {
        return driver.getCurrentUrl();
    }

    public void searchService(String query) {
        wait.until(ExpectedConditions.elementToBeClickable(searchButton)).click();

        WebElement input = wait.until(
                ExpectedConditions.elementToBeClickable(searchInput));
        input.click();
        input.sendKeys(query);
    }

    public boolean isSearchResultDisplayed() {
        return wait.until(
                ExpectedConditions.visibilityOfElementLocated(searchResult)).isDisplayed();
    }
}