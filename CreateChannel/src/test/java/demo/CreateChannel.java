package demo;


import java.util.List;
import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;



public class CreateChannel {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		WebDriver driver = new ChromeDriver();
		driver.get("http://103.78.165.147:5000/core/dashboard");
		Thread.sleep(2000);
		driver.manage().window().maximize();
		Thread.sleep(2000);
		WebElement email = driver.findElement(By.xpath("/html/body/app-root/app-core/div/app-login/div/div/div[2]/form/div/div[1]/input"));
		email.sendKeys("onnet@gmail.com");
		WebElement password = driver.findElement(By.xpath("/html/body/app-root/app-core/div/app-login/div/div/div[2]/form/div/div[2]/div/input"));
		password.sendKeys("Onnet@123");
		
		WebElement Login= driver.findElement(By.xpath("/html/body/app-root/app-core/div/app-login/div/div/div[2]/form/div/div[3]/button"));
		Login.click();
		Thread.sleep(5000);

		
		WebElement content = driver.findElement(By.xpath("//*[@id=\"main-menu-id2\"]/span"));
		content.click();
		Thread.sleep(2000);
		
		WebElement Channel = driver.findElement(By.xpath("//*[@id=\"subMenu2\"]/li[2]"));
		Channel .click();
		Thread.sleep(2000);
		
		WebElement Addnew = driver.findElement(By.xpath("/html/body/app-root/app-core/div/app-list-channel/div/div[1]/a/button"));
		Addnew.click();
		Thread.sleep(2000);
		
		WebElement Name = driver.findElement(By.xpath("/html/body/app-root/app-core/div/app-create-channel/div/form/div/div/div[1]/input"));
		Name.sendKeys("VELICHAM");
		
		WebElement Lcn = driver.findElement(By.xpath("/html/body/app-root/app-core/div/app-create-channel/div/form/div/div/div[2]/input"));
		Lcn.clear();
		Lcn.sendKeys("155");
		
		WebElement Description = driver.findElement(By.xpath("/html/body/app-root/app-core/div/app-create-channel/div/form/div/div/div[3]/textarea"));
		Description.sendKeys("VELICHAM");
		
		WebElement UnicastUrl= driver.findElement(By.xpath("/html/body/app-root/app-core/div/app-create-channel/div/form/div/div/div[4]/input"));
		UnicastUrl.sendKeys("http://");
		
		WebElement Protocol = driver.findElement(By.xpath("/html/body/app-root/app-core/div/app-create-channel/div/form/div/div/div[13]/input"));
		Protocol.sendKeys("hls");
		Thread.sleep(2000);
		
	/*	WebElement Qualitydd= driver.findElement(By.xpath("/html/body/app-root/app-core/div/app-create-channel/div/form/div/div/div[8]/select"));
		Qualitydd.click();
		Thread.sleep(1000);
		WebElement SD = driver.findElement(By.xpath("/html/body/app-root/app-core/div/app-create-channel/div/form/div/div/div[8]/select/option[2]"));
		SD.click();
	*/	
		
		WebElement qualityDropdown = driver.findElement(By.cssSelector("select[formcontrolname='quality']"));
        Select select = new Select(qualityDropdown);
        select.selectByVisibleText("SD");
		
		WebElement Broadcasterdd = driver.findElement(By.xpath("/html/body/app-root/app-core/div/app-create-channel/div/form/div/div/div[14]/select"));
		Broadcasterdd.click();	
		Thread.sleep(1000);
		WebElement VkDigital = driver.findElement(By.xpath("/html/body/app-root/app-core/div/app-create-channel/div/form/div/div/div[14]/select/option[2]"));
		VkDigital.click();
		Broadcasterdd.click();		Thread.sleep(1000);

		
		
		
		WebElement PackageDD = driver.findElement(By.xpath("/html/body/app-root/app-core/div/app-create-channel/div/form/div/div/div[15]/ng-multiselect-dropdown/div/div[1]/span/span[2]/span"));
		PackageDD.click();
		Thread.sleep(1000);
		WebElement demooption = driver.findElement(By.xpath("/html/body/app-root/app-core/div/app-create-channel/div/form/div/div/div[15]/ng-multiselect-dropdown/div/div[2]/ul[2]/li/div"));
		demooption.click();Thread.sleep(1000);
		
		WebElement Type = driver.findElement(By.xpath("/html/body/app-root/app-core/div/app-create-channel/div/form/div/div/div[9]/select"));
		Type.click();
		Thread.sleep(1000);
		WebElement Free= driver.findElement(By.xpath("/html/body/app-root/app-core/div/app-create-channel/div/form/div/div/div[9]/select/option[2]"));
		Free.click();Thread.sleep(1000);
		
		
		
		
		
	}

}
