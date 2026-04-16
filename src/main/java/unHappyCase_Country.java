import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import java.time.Duration;
/*  Bỏ trường Country
    → submit thất bại */

public class unHappyCase_Country {
    static WebDriver driver = null;
    static void main(String[] args) {
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.get("https://saucelabs.com/request-demo");
        //Nhập địa chỉ email
        WebElement email = driver.findElement(By.id("Email"));
        email.sendKeys("gianght.tx@gmail.com");
        //Nhập FirstName
        WebElement firstName = driver.findElement(By.id("FirstName"));
        firstName.sendKeys("Thị");
        //Nhập LastName
        WebElement lastName = driver.findElement(By.id("LastName"));
        lastName.sendKeys("Giang");
        //Nhập Company
        WebElement company = driver.findElement(By.id("Company"));
        company.sendKeys("Dev Pro");
        //Nhập Phone Number
        WebElement phone = driver.findElement(By.id("Phone"));
        phone.sendKeys("1234567890");
        //Chọn Interest
        WebElement interest = driver.findElement(By.xpath("//select[@id=\"Solution_Interest__c\"]/option[text()=\"Scalable Test Automation \"]"));
        interest.click();
        //Click checkbox id="LblmktoCheckbox_47709_0"
        WebElement checkbox = driver.findElement(By.id("LblmktoCheckbox_47709_0"));
        checkbox.click();
        //Click button class="mktoButton"
        WebElement button = driver.findElement(By.className("mktoButton"));
        button.click();
        System.out.printf("Thất bại.\n Bạn vui lòng điền đủ thông tin !!!");
    }
}
