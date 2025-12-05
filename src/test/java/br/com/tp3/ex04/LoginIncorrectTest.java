package br.com.tp3.ex04;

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

public class LoginIncorrectTest {

    @Test
    void loginComCredenciaisInvalidas() {
        WebDriverManager.chromedriver().setup();
        WebDriver driver = new ChromeDriver();
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));

        driver.get("https://automationexercise.com/");

        wait.until(ExpectedConditions.elementToBeClickable(By.cssSelector("a[href='/login']"))).click();

        wait.until(ExpectedConditions.visibilityOfElementLocated(By.name("email")))
                .sendKeys("emailInvalido@test.com");

        driver.findElement(By.name("password"))
                .sendKeys("senhainvalida");

        driver.findElement(By.cssSelector("button[data-qa='login-button']")).click();

        WebElement msgErro = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.xpath("//p[contains(text(),'Your email or password is incorrect!')]")
                )
        );

        assertTrue(
                msgErro.getText().contains("Your email or password is incorrect!"),
                "Mensagem de erro não apareceu!"
        );

        driver.quit();
    }
}