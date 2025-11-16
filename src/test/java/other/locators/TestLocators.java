package other.locators;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.firefox.FirefoxOptions;

import java.util.List;
import java.util.Set;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class TestLocators {
    private WebDriver driver;

    private static final String baseUrl = "https://www.labirint.ru/";

    @BeforeEach
    public void setUp() {
        ChromeOptions options = new ChromeOptions();
        options.setPageLoadStrategy(PageLoadStrategy.NORMAL);
        driver = new ChromeDriver(options);
        driver.get(baseUrl);

        driver.manage().window().setPosition(new Point(200, 0));
    }

    @Test
    public void testFindInputCSS() {
        WebElement inputFind = driver.findElement(By.cssSelector("input[placeholder='Поиск по Лабиринту']"));
//        WebElement inputFind = driver.findElement(By.cssSelector("input[placeholder='Поиск по Лабиринту'][class='b-header-b-search-e-input']"));
        inputFind.sendKeys("Калейдоскоп");
    }

    @Test
    public void testFindInputXPATH() {
        WebElement inputFind = driver.findElement(By.xpath("//input[@placeholder='Поиск по Лабиринту']"));
        inputFind.sendKeys("Калейдоскоп");
    }

    @Test
    public void testFindCartXPATH() {
//        WebElement cartButton = driver.findElement(By.xpath("//*[text() = 'Корзина']"));
        WebElement cartButton = findElementByText("*","Корзина");
        cartButton.click();
    }

    @Test
    public void testFindElementByFollowingSib() {
        //WebElement cartButton = driver.findElement(By.xpath("//*[text() = 'Корзина']"));
        WebElement a = driver.findElement(By.xpath("//span[@class='product-title large-name']/.."));
        WebElement span = findFollowingElement(a, "span");
        span.click();
    }

    @Test
    public void testFindButton() {
        WebElement header = driver.findElement(By.xpath("//span[@class='b-header-b-search-outer-e-input']"));
        WebElement button = findFollowingElement(header, "button");
        button.click();
    }

    @Test
    public void testFindAllDivs() {
        List<WebElement> divs = driver.findElements(By.xpath("//div"));
        System.out.println(divs.size());
        System.out.println(divs.get(4));
    }

    private WebElement findElementByText(String tagName, String text) {
        return driver.findElement(By.xpath("//"+ tagName + "[text()='" + text + "']"));
    }

    private WebElement findFollowingElement(WebElement element, String siblingTag) {
        return element.findElement(By.xpath( "following-sibling::" + siblingTag));
    }

    @AfterEach
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
}
