package com.diegooquendo.automation.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class LoginPage {

    private WebDriver driver;

    private By campoUsuario = By.id("user-name");
    private By campoClave = By.id("password");
    private By botonLogin = By.id("login-button");

    public LoginPage(WebDriver driver){
        this.driver = driver;
    }

    public void abrir(){
        driver.get("https://www.saucedemo.com/");
    }

    public void ingresarUsuario(String usuario){
        driver.findElement(campoUsuario).sendKeys(usuario);
    }

    public void ingresarClave(String clave){
        driver.findElement(campoClave).sendKeys(clave);
    }

    public void clickBotonLogin(){
        driver.findElement(botonLogin).click();
    }

    public void login(String usuario,String clave){
        ingresarUsuario(usuario);
        ingresarClave(clave);
        clickBotonLogin();
    }

}
