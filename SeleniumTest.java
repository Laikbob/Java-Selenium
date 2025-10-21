import org.junit.jupiter.api.*;
import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;

class SeleniumTest {

    WebDriver driver;
    WebDriverWait wait;

    @BeforeEach
    void setUp() {
        // Настройка WebDriver для Chrome
        System.setProperty("webdriver.chrome.driver", "path/to/chromedriver"); 
        driver = new ChromeDriver();
        wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    @AfterEach
    void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }

    @Test
    void testSampleAppLogin() {
        driver.get("https://uitestingplayground.com/sampleapp");

        // Ввод имени и пароля
        driver.findElement(By.id("username")).sendKeys("testUser");
        driver.findElement(By.id("password")).sendKeys("pwd");
        driver.findElement(By.cssSelector("input[type='submit']")).click();

        // Ожидание появления текста "Welcome, testUser!"
        WebElement welcomeMessage = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("loginstatus")));

        // Проверка наличия текста на странице
        Assertions.assertTrue(welcomeMessage.getText().contains("Welcome, testUser!"));
    }
}
