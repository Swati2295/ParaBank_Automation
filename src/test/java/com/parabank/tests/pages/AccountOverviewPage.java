package com.parabank.tests.pages;
import com.parabank.framework.utils.WaitUtils;
import org.openqa.selenium.*;
import org.openqa.selenium.support.*;

public class AccountOverviewPage {
    WebDriver driver;
    WaitUtils wait;

    public AccountOverviewPage(WebDriver d){
        driver=d;
        PageFactory.initElements(driver,this);
        wait=new WaitUtils(driver,10);
    }

    @FindBy(tagName="h1") WebElement heading;

    public String getHeading(){
        return wait.visible(heading).getText();
    }
}
