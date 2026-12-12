package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class LoginPage {
    private WebDriver driver;

    private By email = By.cssSelector("input[name='customer[email]']");
    private By password = By.cssSelector("input[name='customer[password]']");
    private By signIn = By.cssSelector("form[action*='/account/login'] button[type='submit'], form[action*='/account/login'] input[type='submit']");

    public LoginPage(WebDriver driver) {
        this.driver = driver;
    }

    public void open() {
        driver.get("https://thedrchoice.com/account/login");
    }

    public void enterEmail(String value) {
        driver.findElement(email).sendKeys(value);
    }

    public void enterPassword(String value) {
        driver.findElement(password).sendKeys(value);
    }

    public void clickSignIn() {
        removePopup();
        WebElement button = driver.findElement(signIn);
        ((JavascriptExecutor) driver).executeScript("arguments[0].click();", button);
    }

    public void login(String e, String p) {
        enterEmail(e);
        enterPassword(p);
        clickSignIn();
    }

    public String emailValidationMessage() {
        return validation(driver.findElement(email));
    }

    public String passwordValidationMessage() {
        return validation(driver.findElement(password));
    }

    private String validation(WebElement el) {
        return (String) ((JavascriptExecutor) driver)
                .executeScript("return arguments[0].validationMessage;", el);
    }

    private void removePopup() {
        ((JavascriptExecutor) driver).executeScript(
            "var p = document.getElementById('flo-marketing-popup'); if (p) { p.remove(); }");
    }

    public String pageText() {
        return driver.findElement(By.tagName("body")).getText();
    }
}