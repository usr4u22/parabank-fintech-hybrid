// Hooks.java
package hooks;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import Base.DriverFactory;
import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.Scenario;

public class Hooks {
    @Before("@UI or @Hybrid")
    public void startBrowser() {
        DriverFactory.initDriver();
    }

    @After("@UI or @Hybrid")
    public void stopBrowser(Scenario scenario) {
        if (scenario.isFailed() && DriverFactory.getDriver() != null) {
            byte[] screenshot = ((TakesScreenshot) DriverFactory.getDriver()).getScreenshotAs(OutputType.BYTES);
            scenario.attach(screenshot, "image/png", "Failure_Screenshot");
        }
        DriverFactory.quitDriver();
    }
}