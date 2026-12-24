package lesson10;

import lesson10.pages.MtsHomePage;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.WebElement;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class MtsTest extends BaseTest {

    private MtsHomePage mtsHomePage;

    @BeforeEach
    void openPage() {
        mtsHomePage = new MtsHomePage(driver, wait);
        mtsHomePage.openPage();
    }

    @Test
    @DisplayName("Проверка заголовка блока «Самое нужное»")
    void checkBlockTitle() {
        assertEquals("Самое нужное", mtsHomePage.getBlockTitle());
    }

    @Test
    @DisplayName("Проверка отображения всех иконок услуг")
    void testServiceIcons() {
        List<WebElement> icons = mtsHomePage.getServiceIcons();

        assertEquals(6, icons.size());

        for (WebElement icon : icons) {
            assertTrue(icon.isDisplayed());
        }
    }

    @Test
    @DisplayName("Проверка перехода на страницу eSIM")
    void testEsimNavigation() {
        mtsHomePage.clickEsimCard();

        assertTrue(mtsHomePage.getCurrentUrl().contains("/personal/sim-to-esim-page"));
    }

    @Test
    @DisplayName("Проверка поиска услуги «Безлимит на такси за границей»")
    void testSearchService() {
        mtsHomePage.searchService("Безлимиты");

        assertTrue(mtsHomePage.isSearchResultDisplayed());
    }
}
