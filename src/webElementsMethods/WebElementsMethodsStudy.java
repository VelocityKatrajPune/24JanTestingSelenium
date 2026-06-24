package webElementsMethods;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class WebElementsMethodsStudy {
    public static void main(String[] args) throws InterruptedException {
        WebDriver driver = new ChromeDriver();
        driver.get("https://rahulshettyacademy.com/AutomationPractice/");
        driver.manage().window().maximize();
        Thread.sleep(3000);
        //  driver.findElement(By.xpath("//input[@value='radio1']")).click();

        //   driver.findElement(By.xpath("//a[@id='opentab']")).click();
        //radio buttons, check boxes, button, links
        Thread.sleep(5000);

        //how to write in text box

        driver.findElement(By.xpath("//input[@id='name']")).sendKeys("Velocity");


        driver.quit();


    }
}
