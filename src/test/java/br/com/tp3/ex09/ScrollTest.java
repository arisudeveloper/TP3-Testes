package br.com.tp3.ex09;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.junit.jupiter.api.*;
import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class ScrollTest {

    WebDriver driver;
    WebDriverWait wait;

    @BeforeEach
    public void setup() {
        WebDriverManager.chromedriver().setup();
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        wait = new WebDriverWait(driver, Duration.ofSeconds(30));
        driver.get("https://automationexercise.com");
    }

    @Test
    @DisplayName("Teste de Scroll Down e Scroll Up")
    public void scrollDownAndUp() {
        WebElement subscription = wait.until(
                ExpectedConditions.presenceOfElementLocated(By.id("susbscribe_email"))
        );
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", subscription);

        Assertions.assertTrue(subscription.isDisplayed(), "Elemento Subscription visível após scroll down");

        WebElement scrollUpBtn = wait.until(
                ExpectedConditions.elementToBeClickable(By.id("scrollUp"))
        );
        scrollUpBtn.click();

        WebElement logo = driver.findElement(By.cssSelector(".logo"));
        Assertions.assertTrue(logo.isDisplayed(), "Topo da página visível após scroll up");
    }

    @AfterEach
    public void tearDown() {
        driver.quit();
    }
}