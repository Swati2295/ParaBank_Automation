package com.parabank.tests.tests;
import com.parabank.tests.base.BaseTest;
import com.parabank.tests.pages.*;
import org.testng.Assert;
import org.testng.annotations.Test;

public class LoginTest extends BaseTest {

    @Test
    public void verifyLogin(){
        LoginPage login = new LoginPage(driver);
        login.open();
        login.login("john","demo");
        AccountOverviewPage account = new AccountOverviewPage(driver);
        Assert.assertTrue(account.getHeading().contains("Accounts Overview"),"Login failed");
    }
}
