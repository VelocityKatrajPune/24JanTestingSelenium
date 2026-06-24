package wait;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class ExplicitWaitStudy {
    public static void main(String[] args) {
        WebDriver driver = new ChromeDriver();
        driver.get("https://www.discoveryplus.in/");
        WebDriverWait wait= new WebDriverWait(driver, Duration.ofSeconds(6));
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("(//h6[text()='Sign In'])[2]")));
        driver.findElement(By.xpath("(//h6[text()='Sign In'])[2]")).click();
    }
}
