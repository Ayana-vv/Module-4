package other;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class FirstTest {
    WebDriver driver;

    private static final String baseUrl = "https://www.labirint.ru/";

    @BeforeEach
    public void setUp() {
        driver = new ChromeDriver();
        driver.manage().window().setPosition(new Point(200, 0));
        driver.get(baseUrl);
    }

    @Test
    public void testUrl() {
        String url = driver.getCurrentUrl();
        String title = driver.getTitle();
        String pageSource = driver.getPageSource();
        assertEquals(baseUrl, url);
    }

    @Test
    public void testGet() {
        driver.get(baseUrl);
        driver.get(baseUrl + "rating");
    }

    @Test
    public void testNavigate() {
        driver.navigate().to(baseUrl);
        driver.navigate().refresh();
        driver.navigate().back();
        driver.navigate().forward();
    }

    @Test
    public void testJs() {
        driver.get("https://the-internet.herokuapp.com/javascript_alerts");

        Alert alert = driver.switchTo().alert();
        alert.sendKeys("Text");
        alert.accept();
        assertEquals("I am a JS prompt", alert.getText());
    }

    @Test
    public void testManage() {
//        driver.manage().window().fullscreen();
        driver.manage().window().maximize();
        driver.manage().addCookie(new Cookie("cookie_policy", "1"));
        driver.navigate().refresh();
    }

    @AfterEach
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
}
