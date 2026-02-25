package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import utils.WaitUtils;

public class LoginPage {

    private WebDriver driver;
    private WaitUtils wait;

    private By username = By.name("username");
    private By password = By.name("password");
    private By loginBtn = By.xpath("//button[@type='submit']");
    private By errorMsg = By.xpath("//p[contains(@class,'oxd-alert-content-text')]");

    public LoginPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WaitUtils(driver);
    }

    public void login(String user, String pass) {
        wait.waitForVisibility(username).sendKeys(user);
        wait.waitForVisibility(password).sendKeys(pass);
        wait.waitForClickability(loginBtn).click();
    }

    public boolean isErrorDisplayed() {
        return wait.waitForVisibility(errorMsg).isDisplayed();
    }
}