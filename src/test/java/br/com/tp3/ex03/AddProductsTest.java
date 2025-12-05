package br.com.tp3.ex03;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

import static org.junit.jupiter.api.Assertions.assertTrue;

public class AddProductsTest {

    @Test
    void adicionarProdutoNoCarrinho() {
        WebDriverManager.chromedriver().setup();
        WebDriver driver = new ChromeDriver();
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));

        driver.get("https://automationexercise.com/");

        WebElement productsBtn = wait.until(
                ExpectedConditions.elementToBeClickable(By.xpath("//a[@href='/products']"))
        );
        productsBtn.click();

        wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector(".product-image-wrapper")));

        WebElement addBtn = driver.findElements(By.cssSelector(".add-to-cart")).get(0);
        addBtn.click();

        WebElement popup = wait.until(
                ExpectedConditions.visibilityOfElementLocated(By.cssSelector(".modal-content"))
        );

        assertTrue(popup.getText().contains("Added!"));

        driver.findElement(By.cssSelector(".btn.btn-success.close-modal.btn-block")).click();

        driver.quit();
    }
}
