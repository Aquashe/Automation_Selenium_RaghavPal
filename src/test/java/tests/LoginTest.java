package tests;

import com.framework.base.BaseTest;
import com.framework.pages.LoginPage;
import org.testng.Assert;
import org.testng.annotations.Test;

public class LoginTest extends BaseTest {

    @Test
    public void validLoginPage(){
        Assert.assertEquals(LoginPage.getStringTitleAdminAreaDemo(),"Admin area demo");
        LoginPage.performLoginPage("admin@yourstore.com","admin",true);
    }
}
