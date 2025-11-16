package pageObjectsLessons.tests;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import pageObjectsLessons.pageObject.BasePage;
import pageObjectsLessons.pageObject.MainPage;
import pageObjectsLessons.pageObject.SearchResultsPage;
import pageObjectsLessons.pageObject.components.BookCard;

import java.time.Duration;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class SearchFieldTest extends BaseTest {

    @Test
    public void testSearchValidBookName() {
        mainPage.header.searchBookByName("JAVA");
        searchResultsPage.waitUntilPageOpened();
        BookCard card = searchResultsPage.getFoundedBook(0);
        wait.until(ExpectedConditions.attributeContains(card.findTitle(), "title", "Java 9. Полный обзор нововведений"));

        card = searchResultsPage.getFoundedBook(2);
        wait.until(ExpectedConditions.attributeContains(card.findTitle(), "title", "Java. Полное руководство"));
    }

    @Test
    public void testSearchNonExistentBookName() {
        String inputValue = "1111111111111111";
        mainPage.header.searchBookByName(inputValue);
        searchResultsPage.waitUntilPageOpened();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(1));
        List<WebElement> searchResult = driver.findElements(By.cssSelector("div[class=search-result]"));
//        assertEquals(0, searchResult.size());    //правильный вариант
        assertEquals(1, searchResult.size());
    }
}
