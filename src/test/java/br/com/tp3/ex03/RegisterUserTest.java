package br.com.tp3.ex03;

import org.junit.jupiter.api.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import static org.junit.jupiter.api.Assertions.assertTrue;

public class RegisterUserTest {

    @Test
    void registrarNovoUsuario() {
        WebDriver driver = new ChromeDriver();
        driver.get("https://automationexercise.com/");

        driver.findElement(By.linkText("Signup / Login")).click();

        driver.findElement(By.name("name")).sendKeys("Alice Teste");
        driver.findElement(By.cssSelector("input[data-qa='signup-email']")).sendKeys("aliceteste" + System.currentTimeMillis() + "@gmail.com");
        driver.findElement(By.cssSelector("button[data-qa='signup-button']")).click();

        driver.findElement(By.id("id_gender2")).click();
        driver.findElement(By.id("password")).sendKeys("123456");

        driver.findElement(By.id("first_name")).sendKeys("Alice");
        driver.findElement(By.id("last_name")).sendKeys("Santos");
        driver.findElement(By.id("address1")).sendKeys("Rua do Teste");
        driver.findElement(By.id("state")).sendKeys("RJ");
        driver.findElement(By.id("city")).sendKeys("Rio de Janeiro");
        driver.findElement(By.id("zipcode")).sendKeys("11111-000");
        driver.findElement(By.id("mobile_number")).sendKeys("21999999999");

        driver.findElement(By.cssSelector("button[data-qa='create-account']")).click();


        WebElement msg = driver.findElement(By.cssSelector("h2[data-qa='account-created']"));
        assertTrue(msg.getText().contains("ACCOUNT CREATED"));

        driver.quit();
    }
}
