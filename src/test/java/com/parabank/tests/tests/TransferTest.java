package com.parabank.tests.tests;
import com.parabank.tests.base.BaseTest;
import com.parabank.tests.pages.*;
import org.testng.Assert;
import org.testng.annotations.Test;

public class TransferTest extends BaseTest {

    @Test
    public void verifyFundTransfer(){
        LoginPage login=new LoginPage(driver);
        login.open();
        login.login("john","demo");

        TransferPage tp=new TransferPage(driver);
        tp.openTransferPage();
        tp.transferMoney("200");

        Assert.assertTrue(tp.getMessage().contains("Complete"),"Transfer Failed");
    }
}
