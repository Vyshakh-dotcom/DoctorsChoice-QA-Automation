package tests;

import org.testng.Assert;
import org.testng.annotations.Test;

import base.BaseTest;
import pages.LoginPage;

public class LoginTest extends BaseTest {

    private static final String EMAIL = "test_user@example.com";
    private static final String PASS = "YourPassword";
    
    @Test(description = "DC_LOG_03 - invalid password")
    public void invalidPassword() {
        LoginPage lp = new LoginPage(driver);
        lp.open();
        lp.login(EMAIL, "Wrong@999");
        Assert.assertTrue(lp.pageText().contains("Incorrect email or password"));
    }

    @Test(description = "DC_LOG_06 - blank email")
    public void blankEmail() {
        LoginPage lp = new LoginPage(driver);
        lp.open();
        lp.enterPassword(PASS);
        lp.clickSignIn();
        Assert.assertFalse(lp.emailValidationMessage().isEmpty(), "No validation for blank email");
    }

    @Test(description = "DC_LOG_07 - blank password (known BUG_DC_08)")
    public void blankPassword() {
        LoginPage lp = new LoginPage(driver);
        lp.open();
        lp.enterEmail(EMAIL);
        lp.clickSignIn();
        Assert.assertFalse(lp.passwordValidationMessage().isEmpty(), "No validation for blank password");
    }
}