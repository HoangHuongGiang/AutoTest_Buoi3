import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import java.time.Duration;
/*  Bỏ trường Interest
    → submit thất bại */

public class unHappyCase_Interest {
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
        //Chọn Country
        WebElement country = driver.findElement(By.xpath("//select[@id=\"Country\"]/option[text()=\"Vietnam\"]"));
        country.click();
        //Click checkbox id="LblmktoCheckbox_47709_0"
        WebElement checkbox = driver.findElement(By.id("LblmktoCheckbox_47709_0"));
        checkbox.click();
        //Click button class="mktoButton"
        WebElement button = driver.findElement(By.className("mktoButton"));
        button.click();
        System.out.printf("Thất bại.\n Bạn vui lòng điền đủ thông tin !!!");
    }
}

