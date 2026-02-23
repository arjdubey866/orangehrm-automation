package tests;

import base.BaseTest;
import org.testng.annotations.Test;
import pages.LoginPage;
import pages.AdminPage;

public class AdminTest extends BaseTest {

    @Test
    public void addAdminUserTest() {

        LoginPage loginPage = new LoginPage(driver);
        loginPage.login("Admin", "admin123");

        AdminPage adminPage = new AdminPage(driver);
        adminPage.clickAdmin();
        adminPage.addUser();
    }
}