package tests;

import com.framework.base.BaseTest;
import com.framework.pages.HomePage;
import com.framework.pages.LoginPage;
import com.framework.util.ExtentReportManager;
import org.testng.Assert;
import org.testng.annotations.Test;

public class LoginTest extends BaseTest {

    @Test
    public void invalidLoginPage(){
        test = ExtentReportManager.createTest("Login Test Invalid");

        LoginPage loginPage = new LoginPage(webDriver);
        LoginPage.performLoginPage("admin@yourstore.com","admin123",true);
        Assert.assertNotEquals(webDriver.getTitle(), HomePage.getStringTitleDashboard());
    }

    @Test
    public void validLoginPage(){
        test = ExtentReportManager.createTest("Login Test Valid");

        LoginPage loginPage = new LoginPage(webDriver);
        LoginPage.performLoginPage("admin@yourstore.com","admin",true);
        Assert.assertEquals(webDriver.getTitle().trim(), HomePage.getStringTitleDashboard());
        test.info("Login  Successful...");
    }
}
