package tests;

import base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.LoginPage;
import pages.DashboardPage;

public class LoginTest extends BaseTest {

    @Test(priority = 1)
    public void verifyValidLogin() {
        LoginPage loginPage = new LoginPage(driver);
        loginPage.login("Admin", "admin123");

        DashboardPage dashboard = new DashboardPage(driver);
        Assert.assertTrue(dashboard.isDashboardDisplayed());
    }

    @Test(priority = 2)
    public void verifyInvalidLogin() {
        LoginPage loginPage = new LoginPage(driver);
        loginPage.login("Admin", "wrongPassword");

        Assert.assertTrue(loginPage.isErrorDisplayed());
    }

    @Test(priority = 3)
    public void verifyEmptyUsername() {
        LoginPage loginPage = new LoginPage(driver);
        loginPage.login("", "admin123");

        Assert.assertTrue(loginPage.isErrorDisplayed());
    }

    @Test(priority = 4)
    public void verifyLogout() {
        LoginPage loginPage = new LoginPage(driver);
        loginPage.login("Admin", "admin123");

        DashboardPage dashboard = new DashboardPage(driver);
        dashboard.logout();

        Assert.assertTrue(driver.getCurrentUrl().contains("login"));
    }
}