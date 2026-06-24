package webElementsMethods;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class IsDisplayedStudy {
    public static void main(String[] args) throws InterruptedException {
        WebDriver driver = new ChromeDriver();
        driver.get("https://rahulshettyacademy.com/AutomationPractice/");
        driver.manage().window().maximize();
        Thread.sleep(3000);
        WebElement textBox = driver.findElement(By.xpath("//input[@id='displayed-text']"));
        boolean textBoxStatus = textBox.isDisplayed();
        System.out.println("text box status is "+textBoxStatus);
        Thread.sleep(5000);
        driver.findElement(By.id("hide-textbox")).click();
        boolean textBoxStatus1 = textBox.isDisplayed();
        System.out.println("text box status is "+textBoxStatus1);
    }
}
