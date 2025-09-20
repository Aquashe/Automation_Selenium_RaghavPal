package com.framework.pages;

import com.framework.base.BaseTest;
import com.framework.util.Log;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.testng.Assert;

public class LoginPage extends BaseTest {

    private WebDriver driver;

    //PAGE : STRINGS
    public static String getStringTitleAdminAreaDemo() {
        return String.format("Admin area demo");
    }
    public static String getStringTextFieldUsername() {
        return String.format("Email:");
    }
    public static String getStringTextFieldPassword() {
        return String.format("Password:");
    }
    public static String getStringButtonLogin() {
        return String.format("Log in");
    }


    //PAGE : LOCATORS
    @FindBy(xpath = "//h1[text()='Admin area demo']")
    public static  WebElement objectTitleAdminAreaDemo;

    @FindBy(id = "Email")
    public static WebElement objectTextFieldUsername;

    @FindBy(id = "Password")
    public static WebElement objectTextFieldPassword;

    @FindBy(xpath = "//button[text()='Log in']")
    public static WebElement objectButtonLogin;


    //PAGE : METHODS

    public  LoginPage(WebDriver driver){
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }
    public static void verifyLoginPage(){
        test.info("Verify Login Page Elements");

        Log.info("Verifying " + getStringTitleAdminAreaDemo());
        Assert.assertEquals(objectTitleAdminAreaDemo.getText(), getStringTitleAdminAreaDemo());

        Log.info("Verifying " + getStringTextFieldUsername());
        Assert.assertEquals(objectTextFieldUsername.getText(), getStringTextFieldUsername());

        Log.info("Verifying " + getStringTextFieldPassword());
        Assert.assertEquals(objectTextFieldPassword.getText(), getStringTextFieldPassword());

        Log.info("Verifying " + getStringButtonLogin());
        Assert.assertEquals(objectButtonLogin.getText(), getStringButtonLogin());
    }
    public static void enterUsername(String username){
        Log.info("Entering " + getStringTextFieldUsername() + " " + username);
        test.info("Entering " + getStringTextFieldUsername() + " " + username);
        objectTextFieldUsername.clear();
        objectTextFieldUsername.sendKeys(username);
    }
    public static void enterPassword(String password){
        Log.info("Entering " + getStringTextFieldPassword() + " " + password);
        test.info("Entering " + getStringTextFieldPassword() + " " + password);
        objectTextFieldPassword.clear();
        objectTextFieldPassword.sendKeys(password);
    }
    public static void clickButtonLogin(){
        test.info("Clicking Button "+getStringButtonLogin() + "...");
        Log.info("Clicking Button "+getStringButtonLogin() + "...");
        objectButtonLogin.click();
    }
    public static void performLoginPage(String username, String password, boolean clickButtonLogin){
        if(username != null)
            enterUsername(username);
        if(password != null)
            enterPassword(password);
        if(clickButtonLogin)
            clickButtonLogin();


    }
}
