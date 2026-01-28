package com.mitest;

import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import com.mitest.pages.LoginPage;
import com.mitest.pages.ProductsPage;

public class LoginTest {
    WebDriver driver;
    
    @Before
    public void setUp() {
        // Configurar la ruta del chromedriver
        System.setProperty("webdriver.chrome.driver", "./chromedriver.exe");
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        System.out.println("=== Iniciando Test ===");
    }
    
    @Test
    public void testLogin() {
        try {
            // 1. Ir a la página de login de Sauce Demo (página de práctica)
            driver.get("https://www.saucedemo.com/");
            
            
            
            /*  2. Hacer login directamente (sin usar LoginPage por ahora)
            driver.findElement(By.id("user-name")).sendKeys("standard_user");
            driver.findElement(By.id("password")).sendKeys("secret_sauce");
            driver.findElement(By.id("login-button")).click();*/
            LoginPage loginPage = new LoginPage(driver);
            loginPage.login("standard_user", "secret_sauce");
            
            // 3. Creamos el objeto de la pagina de produtos
            ProductsPage productsPage = new ProductsPage(driver);

            // 4. Hacemos clic en el producto
            productsPage.clickFirstProduct();
            

            // 5. Obtenemos y mostramos la descripción
            String description = productsPage.getProductDescription();
            System.out.println(" Descripción del producto.");
            System.out.println(description);
            
            
            
            System.out.println(" Test completado exitosamente - Login realizado");
            
        } catch (Exception e) {
            System.out.println(" Error en el test: " + e.getMessage());
            throw e;
        }
    }
    
    @After
    public void tearDown() {
        // Cerrar el navegador siempre
        if (driver != null) {
            driver.quit();
            System.out.println("=== Navegador cerrado ===");
        }
    }
}
