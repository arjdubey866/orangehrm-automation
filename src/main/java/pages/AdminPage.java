package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import utils.WaitUtils;

public class AdminPage {

    WebDriver driver;

    By adminMenu = By.xpath("//span[text()='Admin']");
    By addBtn = By.xpath("//button[text()=' Add ']");
    By userRoleDropdown = By.xpath("(//div[@class='oxd-select-text'])[1]");

    public AdminPage(WebDriver driver) {
        this.driver = driver;
    }

    public void clickAdmin() {
        driver.findElement(adminMenu).click();
    }

    public void addUser() {

        driver.findElement(addBtn).click();
        driver.findElement(userRoleDropdown).click();
        driver.findElement(By.xpath("//span[text()='Admin']")).click();
    }
}