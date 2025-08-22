package qrCode;
import io.restassured.RestAssured;
import io.restassured.response.Response;
import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.chrome.ChromeOptions;
import java.io.File;
import java.nio.file.Files;
import java.time.Duration;

public class EaseBuzzQRScript {

    public static void main(String[] args) throws Exception {

        Response response = RestAssured
                .given()
                .header("Content-Type", "application/json")
                .body("{\n" +
                        "    \"amount\": \"2\",\n" +
                        "    \"packageName\": \"New\",\n" +
                        "    \"firstName\": \"test\",\n" +
                        "    \"mobileNumber\": \"8105369495\",\n" +
                        "    \"email\": \"test@gmail.com\"\n" +
                        "}")
                .post("http://103.54.101.98/acms/v1.1/payment/payWithEaseBuzz");

        String payUrl = response.jsonPath().getString("data.payUrl");
        String transactionId = response.jsonPath().getString("data.EaseBuzzTransactionID");

        System.out.println("Pay URL: " + payUrl);
        System.out.println("Transaction ID: " + transactionId);

        
        WebDriverManager.chromedriver().setup();

        ChromeOptions options = new ChromeOptions();
        options.addArguments("--headless=new"); 
        options.addArguments("--window-size=1920,1080"); 
        options.addArguments("--disable-gpu");
        options.addArguments("--no-sandbox");
        options.addArguments("--disable-dev-shm-usage");

        WebDriver driver = new ChromeDriver(options);
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));

        driver.get(payUrl);

        WebElement showQRButton = wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//span[@class='lang-en' and text()='Show QR']")));
        showQRButton.click();
        Thread.sleep(3000);

        WebElement qrImg = wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.xpath("//img[@alt='qr-code' and contains(@src,'blob:')]")));
        Thread.sleep(3000); 

        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", qrImg);
        Thread.sleep(1000);

        File screenshot = qrImg.getScreenshotAs(OutputType.FILE);
        String filename = "qr-" + transactionId + ".png";
        File destination = new File(filename);
        Files.copy(screenshot.toPath(), destination.toPath());

        System.out.println(" QR Code saved successfully at: " + destination.getAbsolutePath());

        driver.quit();
    }
}
       