package com.esto.sms.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class DashboardPage {
    WebDriver driver;

    @FindBy(xpath = "//a[text()='Manage']")
    WebElement manageMenu;

    @FindBy(xpath = "//a[text()='MSO']")
    WebElement msoOption;

    public DashboardPage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    public void navigateToMSO() {
        manageMenu.click();
        msoOption.click();
    }
}
