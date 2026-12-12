package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class RegistrationPage {
    private WebDriver driver;

    private By firstName = By.cssSelector("input[name='customer[first_name]']");
    private By lastName = By.cssSelector("input[name='customer[last_name]']");
    private By email = By.cssSelector("input[name='customer[email]']");
    private By password = By.cssSelector("input[name='customer[password]']");
    private By create = By.cssSelector("form[action='/account'] button[type='submit'], form[action='/account'] input[type='submit']");

    public RegistrationPage(WebDriver driver) {
        this.driver = driver;
    }

    public void open() {
        driver.get("https://thedrchoice.com/account/register");
    }

    public void enterFirstName(String v) { driver.findElement(firstName).sendKeys(v); }
    public void enterLastName(String v) { driver.findElement(lastName).sendKeys(v); }
    public void enterEmail(String v) { driver.findElement(email).sendKeys(v); }
    public void enterPassword(String v) { driver.findElement(password).sendKeys(v); }

    public void clickCreate() {
        removePopup();
        WebElement button = driver.findElement(create);
        ((JavascriptExecutor) driver).executeScript("arguments[0].click();", button);
    }

    private void removePopup() {
        ((JavascriptExecutor) driver).executeScript(
            "var p = document.getElementById('flo-marketing-popup'); if (p) { p.remove(); }");
    }

    public String firstNameMessage() {
        return validation(driver.findElement(firstName));
    }

    public String emailMessage() {
        return validation(driver.findElement(email));
    }

    private String validation(WebElement el) {
        return (String) ((JavascriptExecutor) driver)
                .executeScript("return arguments[0].validationMessage;", el);
    }
}