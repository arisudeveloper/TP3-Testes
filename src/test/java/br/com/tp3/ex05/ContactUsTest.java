package br.com.tp3.ex05;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.support.ui.ExpectedConditions;

import java.time.Duration;

import static org.junit.jupiter.api.Assertions.assertTrue;

public class ContactUsTest {

    @Test
    void enviarFormularioContato() {
        WebDriverManager.chromedriver().setup();
        WebDriver driver = new ChromeDriver();

        driver.get("https://automationexercise.com/");
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));

        driver.findElement(By.cssSelector("a[href='/contact_us']")).click();

        driver.findElement(By.name("name")).sendKeys("Alice Teste");
        driver.findElement(By.name("email")).sendKeys("alice@teste.com");
        driver.findElement(By.name("subject")).sendKeys("Teste Automação");
        driver.findElement(By.name("message")).sendKeys("Mensagem enviada via Selenium.");

        WebElement upload = driver.findElement(By.name("upload_file"));
        upload.sendKeys("C:\\Windows\\System32\\drivers\\etc\\hosts");

        driver.findElement(By.name("submit")).click();

        Alert alerta = wait.until(ExpectedConditions.alertIsPresent());
        alerta.accept();

        WebElement sucesso = wait.until(
                ExpectedConditions.visibilityOfElementLocated(By.cssSelector(".status.alert.alert-success"))
        );

        assertTrue(sucesso.getText().contains("Success"));

        driver.quit();
    }
}