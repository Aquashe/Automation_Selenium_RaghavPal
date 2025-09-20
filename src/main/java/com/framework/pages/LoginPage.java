package com.framework.pages;

import com.framework.base.BaseTest;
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
        System.out.println("Entering " + getStringTextFieldUsername() + " " + username);
        getObjectTextFieldUsername().clear();
        getObjectTextFieldUsername().sendKeys(username);
    }
    public static void enterPassword(String password){
        System.out.println("Entering " + getStringTextFieldPassword() + " " + password);
        getObjectTextFieldPassword().clear();
        getObjectTextFieldPassword().sendKeys(password);
    }
    public static void clickButtonLogin(){
        System.out.println("Click Button : "+getStringButtonLogin());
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
