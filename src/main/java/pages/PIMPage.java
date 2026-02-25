package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import utils.WaitUtils;

public class PIMPage {

    private WebDriver driver;
    private WaitUtils wait;

    private By pimHeader = By.xpath("//h6[text()='PIM']");
    private By addEmployeeBtn = By.xpath("//button[normalize-space()='Add']");

    public PIMPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WaitUtils(driver);
    }

    public boolean isPIMPageDisplayed() {
        return wait.waitForVisibility(pimHeader).isDisplayed();
    }

    public boolean isAddEmployeeButtonVisible() {
        return wait.waitForVisibility(addEmployeeBtn).isDisplayed();
    }
}