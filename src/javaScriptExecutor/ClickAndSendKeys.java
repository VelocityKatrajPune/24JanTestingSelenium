package javaScriptExecutor;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class ClickAndSendKeys {
    public static void main(String[] args) throws InterruptedException {
        WebDriver driver = new ChromeDriver();
        driver.get("https://www.tutorialspoint.com/selenium/practice/selenium_automation_practice.php");
        driver.manage().window().maximize();
        Thread.sleep(5000);
        WebElement nameField = driver.findElement(By.cssSelector("#name"));
        //sendKeys using javaScriptExecutor
        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("arguments[0].value='Velocity', ", nameField);
        //click by using javaScriptExecutor
        WebElement maleGender = driver.findElement(By.cssSelector("#gender"));
        js.executeScript("arguments[0].click()", maleGender);
    }
}
