package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import utils.WaitUtils;

public class DashboardPage {

    WebDriver driver;

    // Locator for Dashboard heading
    By dashboardHeader = By.xpath("//h6[text()='Dashboard']");

    public DashboardPage(WebDriver driver) {
        this.driver = driver;
    }

    // Verify Dashboard is displayed
    public boolean isDashboardDisplayed() {
        WaitUtils.waitForElementVisible(driver, driver.findElement(dashboardHeader));
        return driver.findElement(dashboardHeader).isDisplayed();
    }
}