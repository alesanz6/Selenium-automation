# Proyecto de Automatización con Selenium

Proyecto de pruebas automatizadas usando **Selenium WebDriver** con **Java** y el patrón de diseño **Page Object Model (POM)**.

## Tecnologías utilizadas

- **Java 17**
- **Selenium WebDriver 4.16.1**
- **Maven** (gestión de dependencias)
- **JUnit 4** (framework de testing)
- **Page Object Model** (patrón de diseño)

## Descripción

Este proyecto automatiza pruebas en la página de demostración [SauceDemo](https://www.saucedemo.com/):

1. Login con credenciales válidas
2. Navegación a la página de productos
3. Selección de un producto
4. Verificación de descripción del producto

## Cómo ejecutar

### Prerequisitos

- Java 17 o superior
- Maven instalado
- ChromeDriver (descargado y en la raíz del proyecto)

### Instalación

1. Clonar el repositorio:
```bash
git clone https://github.com/TU_USUARIO/logintest.git
cd logintest
```

2. Descargar ChromeDriver:
   - Ir a: https://googlechromelabs.github.io/chrome-for-testing/
   - Descargar la versión compatible con tu Chrome
   - Colocar `chromedriver.exe` en la raíz del proyecto

3. Ejecutar los tests:
```bash
mvn clean test
```

## 📁 Estructura del proyecto
```
logintest/
├── src/
│   ├── main/
│   │   └── java/
│   │       └── com/mitest/pages/
│   │           ├── LoginPage.java
│   │           └── ProductsPage.java
│   └── test/
│       └── java/
│           └── com/mitest/
│               └── LoginTest.java
├── pom.xml
└── README.md
```

##  Características implementadas

-  **Page Object Model** - Separación de lógica de tests y páginas
-  **WebDriverWait** - Esperas explícitas inteligentes
-  **Maven** - Gestión automática de dependencias
-  **Buenas prácticas** - Código limpio y mantenible


##  Autor

**Alejandro Sanz** - [GitHub](https://github.com/alesanz6)

##  Licencia

Este proyecto está bajo la Licencia MIT.