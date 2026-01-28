package com.mitest.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;

public class ProductsPage {
    WebDriver driver;
    WebDriverWait wait;
    
    // Localizador para el primer producto (Sauce Labs Backpack)
    By firstProductTitle = By.id("item_4_title_link");
    
    // Localizador para la descripción del producto (en la página de detalle)
    By productDescription = By.cssSelector(".inventory_details_desc.large_size");
    
    // Constructor
    public ProductsPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }
    
    // Método para hacer clic en el primer producto
    public void clickFirstProduct() {
        try {
            wait.until(ExpectedConditions.elementToBeClickable(firstProductTitle));
            driver.findElement(firstProductTitle).click();
            System.out.println(" Clic en el primer producto");
        } catch (Exception e) {
            System.out.println(" Error al hacer clic en producto: " + e.getMessage());
            throw e;
        }
    }
    
    // Método para obtener la descripción del producto
    public String getProductDescription() {
        try {
            wait.until(ExpectedConditions.visibilityOfElementLocated(productDescription));
            String description = driver.findElement(productDescription).getText();
            System.out.println("✓ Descripción obtenida: " + description);
            return description;
        } catch (Exception e) {
            System.out.println("✗ Error al obtener descripción: " + e.getMessage());
            throw e;
        }
    }
}