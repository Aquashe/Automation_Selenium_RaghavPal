package com.framework.pages;

import com.framework.base.BaseTest;
import com.framework.util.Log;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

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
    public static WebElement getObjectTextFieldUsername(){
        return findWebObject(By.id("Email"));
    }
    public static WebElement getObjectTextFieldPassword(){
        return findWebObject(By.id("Password"));
    }
    public static WebElement getObjectButtonLogin(){
        return findWebObject(By.xpath("//button[text()='Log in']"));
    }


    //PAGE : METHODS
    public  LoginPage(WebDriver driver){
        this.driver = driver;
    }
    public static void enterUsername(String username){
        Log.info("Entering " + getStringTextFieldUsername() + " " + username);
        test.info("Entering " + getStringTextFieldUsername() + " " + username);
        getObjectTextFieldUsername().clear();
        getObjectTextFieldUsername().sendKeys(username);
    }
    public static void enterPassword(String password){
        Log.info("Entering " + getStringTextFieldPassword() + " " + password);
        test.info("Entering " + getStringTextFieldPassword() + " " + password);
        getObjectTextFieldPassword().clear();
        getObjectTextFieldPassword().sendKeys(password);
    }
    public static void clickButtonLogin(){
        test.info("Clicking Button "+getStringButtonLogin() + "...");
        Log.info("Clicking Button "+getStringButtonLogin() + "...");
        getObjectButtonLogin().click();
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
