package tests;

import base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.LoginPage;
import pages.DashboardPage;
import pages.PIMPage;

public class PIMTest extends BaseTest {

    @Test(priority = 1)
    public void verifyPIMPageNavigation() {
        LoginPage login = new LoginPage(driver);
        login.login("Admin", "admin123");

        DashboardPage dashboard = new DashboardPage(driver);
        dashboard.navigateToPIM();

        PIMPage pim = new PIMPage(driver);
        Assert.assertTrue(pim.isPIMPageDisplayed());
    }

    @Test(priority = 2)
    public void verifyAddEmployeeButtonVisible() {
        LoginPage login = new LoginPage(driver);
        login.login("Admin", "admin123");

        DashboardPage dashboard = new DashboardPage(driver);
        dashboard.navigateToPIM();

        PIMPage pim = new PIMPage(driver);
        Assert.assertTrue(pim.isAddEmployeeButtonVisible());
    }

    @Test(priority = 3)
    public void verifyPIMUrl() {
        LoginPage login = new LoginPage(driver);
        login.login("Admin", "admin123");

        DashboardPage dashboard = new DashboardPage(driver);
        dashboard.navigateToPIM();

        Assert.assertTrue(driver.getCurrentUrl().contains("pim"));
    }
}