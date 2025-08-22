package com.esto.sms.tests;

import com.esto.sms.base.BaseTest;
import com.esto.sms.pages.LoginPage;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.time.Duration;

public class LoginTest extends BaseTest {

    @Test(priority = 1)
    public void validLoginTest() {
        LoginPage loginPage = new LoginPage(driver);
        loginPage.openLoginPage();
        loginPage.login("onnet@gmail.com", "OnSystems@123");

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.urlContains("/dashboard"));

        Assert.assertTrue(driver.getCurrentUrl().contains("/dashboard"), "Not redirected to Dashboard");
    }

    @Test(priority = 2)
    public void invalidLoginTest() {
        LoginPage loginPage = new LoginPage(driver);
        loginPage.openLoginPage();
        loginPage.login("jdksvbvk", "Znkhclkjb1");

        String alertText = loginPage.getAlertText();
        Assert.assertEquals(alertText, "Invalid User", "Unexpected alert message");
        loginPage.acceptAlert();
    }

    @Test(priority = 3)
    public void emptyFieldsLoginTest() {
        LoginPage loginPage = new LoginPage(driver);
        loginPage.openLoginPage();
        loginPage.login("", "");
        
        boolean isLoginEnabled= loginPage.isLoginButtonEnabled();
        
        if(!isLoginEnabled)
        {
        	System.out.println("Login Failed: Username and Password are required");
        	//Assert.assertTrue(true);
        }
        
     //   Assert.assertFalse(loginPage.isLoginButtonEnabled(), "Login button should be disabled for empty fields");
    }
}
