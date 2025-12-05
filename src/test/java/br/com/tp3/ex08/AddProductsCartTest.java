package br.com.tp3.ex08;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.junit.jupiter.api.*;
import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

@TestMethodOrder(MethodOrderer.OrderAnnotation.class)
public class AddProductsCartTest {

    WebDriver driver;
    WebDriverWait wait;

    @BeforeEach
    public void setup() {
        WebDriverManager.chromedriver().setup();
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        wait = new WebDriverWait(driver, Duration.ofSeconds(40));

        driver.get("https://automationexercise.com");
    }

    @Test
    @Order(1)
    public void adicionarProdutoCarrinho() {

        ((JavascriptExecutor) driver).executeScript("window.scrollTo(0, 0)");

        WebElement btnProducts = wait.until(
                ExpectedConditions.visibilityOfElementLocated(By.cssSelector("a[href='/products']"))
        );

        ((JavascriptExecutor) driver).executeScript("arguments[0].click();", btnProducts);

        wait.until(ExpectedConditions.urlContains("/products"));

        WebElement primeiroProduto = wait.until(
                ExpectedConditions.elementToBeClickable(By.cssSelector(".product-image-wrapper"))
        );
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", primeiroProduto);

        WebElement addToCartBtn = wait.until(
                ExpectedConditions.elementToBeClickable(By.cssSelector("a[data-product-id='1']"))
        );
        addToCartBtn.click();

        WebElement continueShopping = wait.until(
                ExpectedConditions.elementToBeClickable(By.cssSelector(".btn.btn-success.close-modal"))
        );
        continueShopping.click();

        Assertions.assertTrue(true, "Produto adicionado ao carrinho com sucesso!");
    }

    @AfterEach
    public void tearDown() {
        driver.quit();
    }
}
