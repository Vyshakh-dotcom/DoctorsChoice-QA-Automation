package pages;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

public class HomePage {
    private WebDriver driver;

    private By logo = By.cssSelector("header a[href='/']");
    private By sort = By.xpath("//select[option[@value='price-ascending']]");

    public HomePage(WebDriver driver) {
        this.driver = driver;
    }

    public void open() {
        driver.get("https://thedrchoice.com/");
    }

    public void openShop() {
        driver.get("https://thedrchoice.com/collections/all-products");
    }

    public void clickLogo() {
        driver.findElement(logo).click();
    }

    public void sortByPriceLowToHigh() {
        driver.get("https://thedrchoice.com/collections/all-products?sort_by=price-ascending");
    }
}