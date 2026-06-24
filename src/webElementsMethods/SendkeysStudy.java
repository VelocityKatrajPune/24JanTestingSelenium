package webElementsMethods;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class SendkeysStudy {
    public static void main(String[] args) throws InterruptedException {
        WebDriver driver = new ChromeDriver();
        driver.get("https://www.tutorialspoint.com/selenium/practice/selenium_automation_practice.php");
    //    Thread.sleep(3000);
        driver.manage().window().maximize();
//        driver.findElement(By.xpath("//input[@id='name']")).sendKeys("Velocity");
//
//        driver.findElement(By.xpath("//input[@id='email']")).sendKeys("Test@1234");
//        Thread.sleep(3000);
//        driver.findElement(By.id("name")).clear();
//        Thread.sleep(3000);
//        driver.findElement(By.name("name")).sendKeys("Software Testing");

        WebElement nameField = driver.findElement(By.id("name"));
        nameField.sendKeys("velocity");
      //  Thread.sleep(3000);
        nameField.clear();
        //Thread.sleep(3000);
        nameField.sendKeys("Software Testing");
        driver.findElement(By.cssSelector("input#email")).sendKeys("test@1234");
    }
}
