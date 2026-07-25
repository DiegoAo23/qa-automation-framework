package com.diegooquendo.automation;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

import static org.junit.jupiter.api.Assertions.assertTrue;

public class LoginTest {

    WebDriver driver;

    @BeforeEach
    public void setUp(){
        driver = new ChromeDriver();
        driver.manage().window().maximize();
    }

    @Test
    public void loginExitosoConCredencialesValidas(){
        driver.get("https://www.saucedemo.com/");

        WebElement usuario = driver.findElement(By.id("user-name"));
        WebElement clave = driver.findElement(By.id("password"));
        WebElement botonLogin = driver.findElement(By.id("login-button"));

        usuario.sendKeys("standard_user");
        clave.sendKeys("secret_sauce");
        botonLogin.click();

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.urlContains("inventory.html"));

        assertTrue(driver.getCurrentUrl().contains("inventory.html"));

    }

    @AfterEach
    public void tearDown() {
        driver.quit();
    }
}
