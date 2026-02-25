package tests;

import base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.LoginPage;
import pages.DashboardPage;
import pages.AdminPage;

public class AdminTest extends BaseTest {

    @Test(priority = 1)
    public void verifyAdminPageNavigation() {
        LoginPage login = new LoginPage(driver);
        login.login("Admin", "admin123");

        DashboardPage dashboard = new DashboardPage(driver);
        dashboard.navigateToAdmin();

        AdminPage admin = new AdminPage(driver);
        Assert.assertTrue(admin.isAdminPageDisplayed());
    }

    @Test(priority = 2)
    public void verifyAddUserButtonVisible() {
        LoginPage login = new LoginPage(driver);
        login.login("Admin", "admin123");

        DashboardPage dashboard = new DashboardPage(driver);
        dashboard.navigateToAdmin();

        AdminPage admin = new AdminPage(driver);
        Assert.assertTrue(admin.isAddUserButtonVisible());
    }

    @Test(priority = 3)
    public void verifyAdminPageAfterLogin() {
        LoginPage login = new LoginPage(driver);
        login.login("Admin", "admin123");

        DashboardPage dashboard = new DashboardPage(driver);
        dashboard.navigateToAdmin();

        Assert.assertTrue(driver.getCurrentUrl().contains("admin"));
    }
}