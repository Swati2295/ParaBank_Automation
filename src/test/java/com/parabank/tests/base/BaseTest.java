package com.parabank.tests.base;
import com.parabank.framework.drivers.DriverFactory;
import com.parabank.framework.reports.ExtentManager;
import com.aventstack.extentreports.ExtentReports;
import org.openqa.selenium.WebDriver;
import org.testng.annotations.*;

public class BaseTest {
    public WebDriver driver;
    public ExtentReports extent;

    @BeforeClass
    public void setup(){
        extent = ExtentManager.getInstance();
        driver = DriverFactory.initDriver();
    }

    @AfterClass
    public void tearDown(){
        DriverFactory.quitDriver();
        extent.flush();
    }
}
