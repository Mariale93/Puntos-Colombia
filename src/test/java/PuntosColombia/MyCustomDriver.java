package PuntosColombia; // Debe ser así porque está directo en la carpeta PuntosColombia

import net.thucydides.core.webdriver.DriverSource;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import java.util.Collections;

public class MyCustomDriver implements DriverSource {
    @Override
    public WebDriver newDriver() {
        try {
            ChromeOptions options = new ChromeOptions();

            // 1. Apuntar al binario que descargaste (ajusta tu ruta)
            // Dentro de newDriver()
            options.setBinary("/Users/mariale/Documents/chrome-mac-arm64/Google Chrome for Testing.app/Contents/MacOS/Google Chrome for Testing");

            // 2. Argumentos de evasión para Puntos Colombia
            options.addArguments("--disable-blink-features=AutomationControlled");
            options.setExperimentalOption("excludeSwitches", Collections.singletonList("enable-automation"));
            options.setExperimentalOption("useAutomationExtension", false);

            // 3. Estabilidad para Mac M2
            options.addArguments("--remote-allow-origins=*");
            options.addArguments("--no-sandbox");
            options.addArguments("--disable-gpu");
            options.addArguments("--disable-dev-shm-usage");

            // 4. Forzar User-Agent real
            options.addArguments("user-agent=Mozilla/5.0 (Macintosh; Intel Mac OS X 10_15_7) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/122.0.0.0 Safari/537.36");

            return new ChromeDriver(options);
        }catch (Exception e) {
            e.printStackTrace(); // <--- ESTO ES VITAL: imprimirá el error real en la consola de IntelliJ
            throw new RuntimeException("Error al crear el driver: " + e.getMessage());
        }
    }



    @Override
    public boolean takesScreenshots() {
        return true;
    }
}
