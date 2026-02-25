package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import utils.WaitUtils;

public class AdminPage {

    private WebDriver driver;
    private WaitUtils wait;

    private By adminHeader = By.xpath("//h6[text()='Admin']");
    private By addUserBtn = By.xpath("//button[normalize-space()='Add']");

    public AdminPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WaitUtils(driver);
    }

    public boolean isAdminPageDisplayed() {
        return wait.waitForVisibility(adminHeader).isDisplayed();
    }

    public boolean isAddUserButtonVisible() {
        return wait.waitForVisibility(addUserBtn).isDisplayed();
    }
}