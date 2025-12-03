package com.parabank.framework.utils;
import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.*;
import java.time.Duration;

public class WaitUtils {
    private WebDriverWait wait;
    public WaitUtils(WebDriver driver, long sec) {
        wait = new WebDriverWait(driver, Duration.ofSeconds(sec));
    }
    public WebElement visible(WebElement e){ return wait.until(ExpectedConditions.visibilityOf(e));}
}
