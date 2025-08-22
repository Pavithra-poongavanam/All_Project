package tests;

import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;
import org.testng.annotations.*;

import java.util.List;
import java.util.Random;
import java.util.UUID;
import java.util.concurrent.TimeUnit;

public class CreateSubscriberTest {
    protected WebDriver driver;
    Random random = new Random();

    @Test(priority=0)
    public void setUp() throws InterruptedException {
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        Thread.sleep(2000);

        driver.get("http://103.54.101.98:5000/login");
        Thread.sleep(5000);

        // Login
        driver.findElement(By.xpath("/html/body/app-root/app-core/div/app-login/div/div/div[2]/form/div/div[1]/input")).sendKeys("onnet@gmail.com");
        Thread.sleep(1000);
        driver.findElement(By.xpath("/html/body/app-root/app-core/div/app-login/div/div/div[2]/form/div/div[2]/div/input")).sendKeys("Onnet@123");
        Thread.sleep(1000);
        driver.findElement(By.xpath("/html/body/app-root/app-core/div/app-login/div/div/div[2]/form/div/div[3]/button")).click();
        Thread.sleep(8000);
    }
    @Test(priority=1)
    public void DashBoard() throws InterruptedException
    {
        WebElement dashboard = driver.findElement(By.xpath("/html/body/app-root/app-core/div"));
        if (dashboard.isDisplayed()) {
            System.out.println("Login successful!");
        } else {
            System.out.println("Login failed.");
        }
        Thread.sleep(2000);
        
    }
    
    @Test(priority=2)
    public void Manage() throws InterruptedException {

    	WebElement manage=     driver.findElement(By.xpath("//*[@id=\"main-menu-id1\"]/span"));
    	manage.click();
   
        Thread.sleep(1000);
        driver.findElement(By.xpath("//*[@id=\"subMenu1\"]/li[3]")).click();
        Thread.sleep(5000);
        driver.findElement(By.xpath("//*[@id=\"main-menu-id1\"]/span")).click();
        Thread.sleep(2000);
       // manage.click();
        
        driver.findElement(By.xpath("/html/body/app-root/app-core/div/app-list-subcriber/div/div[1]/div/a")).click();
        Thread.sleep(2000);
    //    driver.findElement(By.xpath("/html/body/app-root/app-core/div/app-list-subcriber/div/div[1]/div/a/button")).click();
    }
@Test(priority= 3)
    public void CreateSubscriber() throws InterruptedException {

    	String firstName = "FN_" + UUID.randomUUID().toString().substring(0, 5);
        String lastName = "LN_" + UUID.randomUUID().toString().substring(0, 5);
        String email = "user" + UUID.randomUUID().toString().substring(0, 5) + "@mailinator.com";
        String mobile = "9" + (100000000 + random.nextInt(899999999));
        String address = "Address_" + UUID.randomUUID().toString().substring(0, 5);

        driver.findElement(By.xpath("//input[@formcontrolname='firstName']")).sendKeys(firstName);
        Thread.sleep(1000);
        driver.findElement(By.xpath("//input[@formcontrolname='lastName']")).sendKeys(lastName);
        Thread.sleep(1000);
        driver.findElement(By.xpath("//input[@formcontrolname='mobile']")).sendKeys(mobile);
        Thread.sleep(1000);
        driver.findElement(By.xpath("//input[@formcontrolname='email']")).sendKeys(email);
        Thread.sleep(1000);
        
        driver.findElement(By.xpath("//textarea[@formcontrolname='billingAddress']")).sendKeys(address);
        Thread.sleep(1000);
        driver.findElement(By.xpath("//textarea[@formcontrolname='installationAddress']")).sendKeys(address);
        Thread.sleep(1000);
        
}
@Test(priority= 4)
public void DropdownSelection() throws InterruptedException {

        // Select dropdowns
        selectRandomDropdown(By.xpath("//select[@formcontrolname='stateCode']"));
        selectRandomDropdown(By.xpath("//select[@formcontrolname='districtCode']"));
        selectRandomDropdown(By.xpath("//select[@formcontrolname='pincode']"));
        selectRandomDropdown(By.xpath("//select[@formcontrolname='status']"));
        selectRandomDropdown(By.xpath("//select[@formcontrolname='gender']"));

      //  selectRandomDropdown(By.xpath("/html/body/app-root/app-core/div/app-create-subcriber/div/form/div/div[1]/div[9]/div/div"));     
    }
@Test(priority= 5)
public void LCOSelection() throws InterruptedException
{
	// Click the LCO dropdown to open the list
	WebElement lcoDropdown = driver.findElement(By.xpath("/html/body/app-root/app-core/div/app-create-subcriber/div/form/div/div[1]/div[9]/div/div[1]"));
	lcoDropdown.click();
	Thread.sleep(1000);

	// Get all LCO options from the list
	List<WebElement> lcoOptions = driver.findElements(By.xpath("/html/body/app-root/app-core/div/app-create-subcriber/div/form/div/div[1]/div[9]/div/div[2]"));

	// Select a random option
	if (!lcoOptions.isEmpty()) {
	    Random rand = new Random();
	    int index = rand.nextInt(lcoOptions.size());
	    WebElement randomOption = lcoOptions.get(index);
	    System.out.println("Selected LCO: " + randomOption.getText());
	    randomOption.click();
	} else {
	    System.out.println("No LCO options found.");
	}

	
}

@Test(priority= 6)
public void Submit() throws InterruptedException
{
	WebElement Submit= driver.findElement(By.xpath("/html/body/app-root/app-core/div/app-create-subcriber/div/form/div/div[2]/div[11]/button"));
	Submit.click();
	Thread.sleep(2000);
}

    // Standard <select> dropdown
    public void selectRandomDropdown(By locator) throws InterruptedException {
        WebElement dropdown = driver.findElement(locator);
        dropdown.click();
        Select select = new Select(dropdown);
        List<WebElement> options = select.getOptions();
        if (options.size() > 1) {
            int randomIndex = random.nextInt(options.size() - 1) + 1;
            select.selectByIndex(randomIndex);
            System.out.println("Selected from dropdown " + locator + ": " + options.get(randomIndex).getText());
        }
    }

  
    
}