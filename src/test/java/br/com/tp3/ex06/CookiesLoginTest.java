package br.com.tp3.ex06;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.Cookie;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import java.io.*;
import java.util.Set;

public class CookiesLoginTest {

    @Test
    void loginComCookies() throws Exception {
        WebDriverManager.chromedriver().setup();
        WebDriver driver = new ChromeDriver();

        driver.get("https://automationexercise.com/");

        File arquivoCookies = new File("cookies.data");

        if (arquivoCookies.exists()) {
            FileReader fr = new FileReader(arquivoCookies);
            BufferedReader br = new BufferedReader(fr);
            String linha;

            while ((linha = br.readLine()) != null) {
                String[] dados = linha.split(";");
                Cookie ck = new Cookie(dados[0], dados[1], dados[2], dados[3], null);
                driver.manage().addCookie(ck);
            }

            driver.navigate().refresh();
            Thread.sleep(3000);
            driver.quit();
            return;
        }

        driver.findElement(By.xpath("//a[contains(text(),'Signup / Login')]")).click();
        driver.findElement(By.name("email")).sendKeys("alice-teste@teste.com");
        driver.findElement(By.name("password")).sendKeys("senhateste");
        driver.findElement(By.xpath("//button[contains(text(),'Login')]")).click();

        Thread.sleep(3000);

        FileWriter fw = new FileWriter(arquivoCookies);
        BufferedWriter bw = new BufferedWriter(fw);

        Set<Cookie> cookies = driver.manage().getCookies();

        for (Cookie cookie : cookies) {
            bw.write(cookie.getName() + ";" + cookie.getValue() + ";" +
                    cookie.getDomain() + ";" + cookie.getPath() + "\n");
        }

        bw.close();
        fw.close();

        driver.quit();
    }
}