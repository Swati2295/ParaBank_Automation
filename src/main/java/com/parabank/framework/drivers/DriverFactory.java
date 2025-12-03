package com.parabank.framework.drivers;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import io.github.bonigarcia.wdm.WebDriverManager;

public class DriverFactory {
    private static ThreadLocal<WebDriver> tlDriver = new ThreadLocal<>();

    public static WebDriver initDriver() {
        WebDriverManager.chromedriver().setup();
        tlDriver.set(new ChromeDriver());
        getDriver().manage().window().maximize();
        return getDriver();
    }
    public static WebDriver getDriver() { return tlDriver.get(); }
    public static void quitDriver() {
        if (getDriver() != null) { getDriver().quit(); tlDriver.remove(); }
    }
}
