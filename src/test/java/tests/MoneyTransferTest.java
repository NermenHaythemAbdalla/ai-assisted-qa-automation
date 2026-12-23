package tests;

import org.testng.Assert;
import org.testng.annotations.Test;
import pages.LoginPage;
import pages.TransferPage;
import utils.BaseTest;

public class MoneyTransferTest extends BaseTest {

    @Test
    public void verifyNegativeMoneyTransferIsRejected() {
        LoginPage loginPage = new LoginPage(driver);
        TransferPage transferPage = new TransferPage(driver);

        loginPage.login("qa_demo_user1", "Pass@1234");
        transferPage.open();
        transferPage.enterAmount("-100");
        transferPage.submit();

        Assert.assertEquals(
                transferPage.getStatus(),
                "Error!",
                "System should reject negative transfer amounts instead of completing the transfer"
        );
    }
}