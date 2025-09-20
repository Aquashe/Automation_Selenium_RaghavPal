package com.framework.pages;

import com.framework.base.BaseTest;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class HomePage extends BaseTest {
    private WebDriver driver;

    //PAGE : STRINGS
    public static String getStringTitleDashboard() {
        return String.format("Dashboard / nopCommerce administration");
    }

    //PAGE : LOCATORS
    @FindBy(xpath = "//h1[contains(text(),'Dashboard')]")
    public static WebElement objectTitleDashboard;

    public  HomePage(WebDriver driver){
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

}
