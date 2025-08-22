package tests;

import base.BaseTest;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.Test;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class SignupTest extends BaseTest {

    @Test
    public void testUserSignup() throws InterruptedException {
    	
    	
    	driver.get("http://103.54.101.98:5000/login");
		driver.manage().window().maximize();
		Thread.sleep(3000);
		 WebElement id = driver.findElement(By.xpath("/html/body/app-root/app-core/div/app-login/div/div/div[2]/form/div/div[1]/input"));
		id.sendKeys("onnet@gmail.com");
		Thread.sleep(1000);
		WebElement password= driver.findElement(By.xpath("/html/body/app-root/app-core/div/app-login/div/div/div[2]/form/div/div[2]/div/input"));
		password.sendKeys("Onnet@123");
		Thread.sleep(1000);
		WebElement Login= driver.findElement(By.xpath("/html/body/app-root/app-core/div/app-login/div/div/div[2]/form/div/div[3]/button"));
		Login.click();
		Thread.sleep(2000);
		WebElement Dashboard = driver.findElement(By.xpath("/html/body/app-root/app-core/div"));
		if(Dashboard.isDisplayed()) {
				System.out.println("Login successful!");
			} else {
				System.out.println("Login failed.");

			}

        
    }
}
