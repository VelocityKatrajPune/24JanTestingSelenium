package wait;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Test {
    public static void main(String[] args) throws InterruptedException {
        WebDriver driver = new ChromeDriver();
        driver.get("https://www.discoveryplus.in/");
        Thread.sleep(5000);
        driver.findElement(By.xpath("(//h6[text()='Sign In'])[2]")).click();
    }
}
