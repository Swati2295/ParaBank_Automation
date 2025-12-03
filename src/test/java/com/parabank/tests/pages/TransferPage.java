package com.parabank.tests.pages;
import com.parabank.framework.utils.WaitUtils;
import org.openqa.selenium.*;
import org.openqa.selenium.support.*;

public class TransferPage {
    WebDriver driver;
    WaitUtils wait;

    public TransferPage(WebDriver d){
        driver=d;
        PageFactory.initElements(driver,this);
        wait=new WaitUtils(driver,10);
    }

    @FindBy(linkText="Transfer Funds") WebElement transferLink;
    @FindBy(id="amount") WebElement amount;
    @FindBy(id="fromAccountId") WebElement fromAcc;
    @FindBy(id="toAccountId") WebElement toAcc;
    @FindBy(css="input.button") WebElement transferBtn;
    @FindBy(css="#rightPanel .title") WebElement msg;

    public void openTransferPage(){ transferLink.click(); }

    public void transferMoney(String amt){
        wait.visible(amount).sendKeys(amt);
        transferBtn.click();
    }

    public String getMessage(){ return wait.visible(msg).getText(); }
}
