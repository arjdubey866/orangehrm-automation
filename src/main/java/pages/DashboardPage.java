package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import utils.WaitUtils;

public class DashboardPage {

    private WebDriver driver;
    private WaitUtils wait;

    private By dashboardHeader = By.xpath("//h6[text()='Dashboard']");
    private By profileMenu = By.xpath("//span[@class='oxd-userdropdown-tab']");
    private By logoutBtn = By.xpath("//a[text()='Logout']");
    private By pimMenu = By.xpath("//span[text()='PIM']");
    private By adminMenu = By.xpath("//span[text()='Admin']");

    public DashboardPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WaitUtils(driver);
    }

    public boolean isDashboardDisplayed() {
        return wait.waitForVisibility(dashboardHeader).isDisplayed();
    }

    public void logout() {
        wait.waitForClickability(profileMenu).click();
        wait.waitForClickability(logoutBtn).click();
    }

    public void navigateToPIM() {
        wait.waitForClickability(pimMenu).click();
    }

    public void navigateToAdmin() {
        wait.waitForClickability(adminMenu).click();
    }
}