package tests;

import org.testng.Assert;
import org.testng.annotations.Test;

import base.BaseTest;
import pages.HomePage;

public class HomePageTest extends BaseTest {

    @Test(description = "DC_HP_06 - header logo navigation")
    public void logoNavigation() {
        HomePage hp = new HomePage(driver);
        hp.openShop();
        hp.clickLogo();
        Assert.assertEquals(driver.getCurrentUrl(), "https://thedrchoice.com/");
    }

    @Test(description = "DC_APL_07 - price sort low to high")
    public void priceSorting() {
        HomePage hp = new HomePage(driver);
        hp.sortByPriceLowToHigh();
        Assert.assertTrue(driver.getCurrentUrl().contains("sort_by=price-ascending"));
        Assert.assertTrue(driver.getTitle().length() > 0, "Page did not load");
    }
}