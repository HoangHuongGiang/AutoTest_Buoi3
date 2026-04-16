import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import java.time.Duration;
/*  Nhập sai định dạng fomat email
    → submit thất bại */

public class unHappyCasse_Email {
    static WebDriver driver = null;

    static void main(String[] args) {
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.get("https://saucelabs.com/request-demo");
        //Nhập địa chỉ email 
        WebElement email = driver.findElement(By.id("Email"));
        email.sendKeys("gianght.txgmail");
        System.out.printf("Thất bại.\n Email không hợp lệ !!!");
    }
}
