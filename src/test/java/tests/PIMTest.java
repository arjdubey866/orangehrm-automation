package tests;

import base.BaseTest;
import org.testng.annotations.Test;
import pages.LoginPage;
import pages.PIMPage;

public class PIMTest extends BaseTest {

    @Test
    public void addEmployeeTest() {

        LoginPage loginPage = new LoginPage(driver);
        loginPage.login("Admin", "admin123");

        PIMPage pimPage = new PIMPage(driver);
        pimPage.addEmployee("Arjit", "Dubey");
    }
}