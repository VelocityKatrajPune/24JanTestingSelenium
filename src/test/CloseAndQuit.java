package test;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class CloseAndQuit {
    public static void main(String[] args) throws InterruptedException {
        WebDriver driver= new ChromeDriver();
        driver.get("https://onlinesbi.sbi.bank.in/");
        Thread.sleep(2000);
        //driver.findElement(By.xpath("//a[text()='Donations']")).click();
        Thread.sleep(5000);
        driver.navigate().to("https://www.axis.bank.in/");


        driver.findElement(By.xpath(""));

       // driver.close();
       // driver.quit();
    }


}
