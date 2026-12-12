package tests;

import org.testng.Assert;
import org.testng.annotations.Test;

import base.BaseTest;
import pages.RegistrationPage;

public class RegistrationTest extends BaseTest {

    @Test(description = "DC_REG_04 - blank first name (known BUG_DC_01)")
    public void blankFirstName() {
        RegistrationPage rp = new RegistrationPage(driver);
        rp.open();
        rp.enterLastName("NK");
        rp.enterEmail("testuserexample.com");
        rp.enterPassword("TestPass@123");
        rp.clickCreate();
        Assert.assertFalse(rp.firstNameMessage().isEmpty(), "No validation for blank first name");
    }

    @Test(description = "DC_REG_08 - invalid email format")
    public void invalidEmail() {
        RegistrationPage rp = new RegistrationPage(driver);
        rp.open();
        rp.enterFirstName("Vaishakh");
        rp.enterLastName("NK");
        rp.enterEmail("testuserexample.com");
        rp.enterPassword("TestPass@123");
        rp.clickCreate();
        Assert.assertFalse(rp.emailMessage().isEmpty(), "Invalid email was accepted");
    }
}