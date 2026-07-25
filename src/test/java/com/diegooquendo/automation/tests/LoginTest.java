package com.diegooquendo.automation.tests;

import com.diegooquendo.automation.pages.InventoryPage;
import com.diegooquendo.automation.pages.LoginPage;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class LoginTest {

    WebDriver driver;
    LoginPage loginPage;
    InventoryPage inventoryPage;

    @BeforeEach
    public void setUp() {
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        loginPage = new LoginPage(driver);
        inventoryPage = new InventoryPage(driver);
    }

    @Test
    public void loginExitosoConCredencialesValidas() {
        loginPage.abrir();
        loginPage.login("standard_user", "secret_sauce");

        assertTrue(inventoryPage.estaCargada());
        assertEquals("Products", inventoryPage.getTituloTexto());
    }

    @AfterEach
    public void tearDown() {
        driver.quit();
    }
}
