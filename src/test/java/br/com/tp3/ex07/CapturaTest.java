package br.com.tp3.ex07;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;

import java.io.File;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class CapturaTest {

    @Test
    void capturarPaginaTest() throws Exception {

        WebDriverManager.chromedriver().setup();
        WebDriver driver = new ChromeDriver();

        driver.get("https://automationexercise.com/");

        driver.findElement(By.cssSelector("a[href='/test_cases']")).click();

        Thread.sleep(2000);

        String timestamp = LocalDateTime.now()
                .format(DateTimeFormatter.ofPattern("yyyyMMdd_HHmmss"));

        File destino = new File("screenshot_testcases_" + timestamp + ".png");

        TakesScreenshot ts = (TakesScreenshot) driver;
        File img = ts.getScreenshotAs(OutputType.FILE);

        img.renameTo(destino);

        driver.quit();
    }
}