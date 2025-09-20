package tests;

import com.framework.base.BaseTest;
import com.framework.pages.LoginPage;
import com.framework.util.ExtentReportManager;
import com.framework.util.Log;
import org.testng.Assert;
import org.testng.annotations.Test;

public class LoginTest extends BaseTest {

    @Test
    public void invalidLoginPage(){
        test = ExtentReportManager.createTest("Login Test Invalid");
        Log.info("Verifying Page title : " + LoginPage.getStringTitleAdminAreaDemo());
        Assert.assertEquals("Admin area demo",LoginPage.getStringTitleAdminAreaDemo());

        LoginPage.performLoginPage("admin@yourstore.com","admin123",true);
        test.info("Login  Successful...");
    }

    @Test
    public void validLoginPage(){
        test = ExtentReportManager.createTest("Login Test Valid");

        Log.info("Verifying Page title : " + LoginPage.getStringTitleAdminAreaDemo());
        Assert.assertEquals("Admin area demo",LoginPage.getStringTitleAdminAreaDemo());

        LoginPage.performLoginPage("admin@yourstore.com","admin",true);
        test.info("Login  Successful...");
    }
}
