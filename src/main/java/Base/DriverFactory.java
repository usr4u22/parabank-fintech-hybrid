package Base;

import java.net.URL;
import java.time.Duration;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.remote.RemoteWebDriver;
import utils.ConfigReader;

public class DriverFactory {
    private static ThreadLocal<WebDriver> driver = new ThreadLocal<>();

   public static void initDriver() {
        String mode = System.getProperty("executionMode", ConfigReader.get("executionMode"));
        ChromeOptions options = new ChromeOptions();
        try {
            if ("remote".equalsIgnoreCase(mode)) {
                options.addArguments("--headless=new", "--no-sandbox", "--disable-dev-shm-usage", "--window-size=1920,1080");
                driver.set(new RemoteWebDriver(new URL(ConfigReader.get("gridUrl")), options));
            } else if ("headless".equalsIgnoreCase(mode)) {
                options.addArguments("--headless=new", "--no-sandbox", "--disable-dev-shm-usage", "--window-size=1920,1080");
                driver.set(new ChromeDriver(options));
            } else {
                driver.set(new ChromeDriver(options));
                getDriver().manage().window().maximize();
            }
            getDriver().manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
        } catch (Exception e) {
            throw new RuntimeException("Driver initialization failed", e);
        }
    }

    public static WebDriver getDriver() {
        return driver.get();
    }

    public static void quitDriver() {
        if (driver.get() != null) {
            driver.get().quit();
            driver.remove();
        }
    }
}
