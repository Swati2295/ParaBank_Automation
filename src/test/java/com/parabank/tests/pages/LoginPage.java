package com.parabank.tests.pages;
import com.parabank.framework.utils.WaitUtils;
import org.openqa.selenium.*;
import org.openqa.selenium.support.*;

public class LoginPage {
    WebDriver driver;
    WaitUtils wait;

    public LoginPage(WebDriver driver){
        this.driver=driver;
        PageFactory.initElements(driver,this);
        wait=new WaitUtils(driver,10);
    }

    @FindBy(name="username") WebElement username;
    @FindBy(name="password") WebElement password;
    @FindBy(css="input.button") WebElement loginBtn;

    public void open(){
        driver.get("https://parabank.parasoft.com/");
    }

    public void login(String user,String pass){
        wait.visible(username).sendKeys(user);
        password.sendKeys(pass);
        loginBtn.click();
    }
}
