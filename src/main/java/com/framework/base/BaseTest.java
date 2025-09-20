package com.framework.base;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

public class BaseTest {
    protected static WebDriver webDriver;

    @BeforeMethod
    public void  setUp(){
        webDriver = new ChromeDriver();
        webDriver.manage().window().maximize();
        webDriver.get("https://admin-demo.nopcommerce.com");
    }

    @AfterMethod
    public void tearDown(){
        if (webDriver != null)
            webDriver.quit();
    }

    public  static WebElement findWebObject(By byLocator){
        return webDriver.findElement(byLocator);
    }

}
