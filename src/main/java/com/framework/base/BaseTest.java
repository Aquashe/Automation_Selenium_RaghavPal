package com.framework.base;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.MediaEntityBuilder;
import com.framework.util.ExtentReportManager;
import com.framework.util.Log;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.ITestResult;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;

public class BaseTest {
    protected static WebDriver webDriver;
    protected static ExtentReports extent;
    protected static ExtentTest test;

    @BeforeMethod
    public void  setUp(){
        Log.info("Starting WebDriver...");
        webDriver = new ChromeDriver();
        webDriver.manage().window().maximize();
        Log.info("Navigating to URL.....");
        webDriver.get("https://admin-demo.nopcommerce.com");
    }

    @AfterMethod
    public void tearDown(ITestResult result){
        if(result.getStatus() == ITestResult.FAILURE){
            String screenshotPath = ExtentReportManager.captureScreenshot(webDriver, "LoginFailure");
            test.fail("Test Failed ... Check screenshots",
                    MediaEntityBuilder.createScreenCaptureFromPath(screenshotPath).build());
        }


        if (webDriver != null) {
            try {
                webDriver.wait(5000);
            } catch (Exception e) {
                e.printStackTrace();
            }

            Log.info("Closing Browser");
            webDriver.quit();
        }
    }

    @BeforeSuite
    public  void setUpReport(){
        extent = ExtentReportManager.getReportInstance();
    }

    @AfterSuite
    public void tearDownReport(){
        extent.flush();
    }

    public  static WebElement findWebObject(By byLocator){
        return webDriver.findElement(byLocator);
    }

}
