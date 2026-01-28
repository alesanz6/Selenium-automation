package com.mitest.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;

public class LoginPage {
    WebDriver driver;
    WebDriverWait wait;
    
    // Localizadores para Sauce Demo
    By usernameField = By.id("user-name");
    By passwordField = By.id("password");
    By loginButton = By.id("login-button");
    
    // Constructor
    public LoginPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }
    
    public void login(String username, String password) {
        try {
            // Esperar a que el campo de usuario, contraseña y clicl sean visible
            wait.until(ExpectedConditions.visibilityOfElementLocated(usernameField));
            driver.findElement(usernameField).sendKeys(username);
            wait.until(ExpectedConditions.visibilityOfElementLocated(passwordField));
            driver.findElement(passwordField).sendKeys(password);
            wait.until(ExpectedConditions.elementToBeClickable(loginButton));
            driver.findElement(loginButton).click();
            System.out.println(" Login realizado con: " + username);
        } catch (Exception e) {
            System.out.println(" Error en login: " + e.getMessage());
            throw e; // Relanzar el error para CI/CD
        }
    }
}