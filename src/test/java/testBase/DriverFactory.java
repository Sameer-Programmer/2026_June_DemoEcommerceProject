package testBase;

import org.openqa.selenium.WebDriver;

public class DriverFactory {

    private static ThreadLocal<WebDriver> tdriver = new ThreadLocal<>();

    // Store Driver
    public static void setDriver(WebDriver driver) {
        tdriver.set(driver);
    }

    // Get Driver
    public static WebDriver getDriver() {
        return tdriver.get();
    }

    // Remove Driver
    public static void unload() {
        tdriver.remove();
    }
}