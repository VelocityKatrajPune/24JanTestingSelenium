package popup;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import java.util.Iterator;

public class AlertPopUpStudy {
    public static void main(String[] args) throws InterruptedException {

        WebDriver driver = new ChromeDriver();
        driver.get("https://demoqa.com/alerts");
        driver.manage().window().maximize();
        Thread.sleep(1000);
        // driver.findElement(By.id("confirmButton")).click();
        Thread.sleep(1000);
        //switch selenium focus from main page to alert
        Alert alt = driver.switchTo().alert();
        //ok button
        //alt.accept();//will click on ok button of alert
        // alt.dismiss();//will click on ok button of alert
        System.out.println(alt.getText());
        String myText = driver.findElement(By.xpath("//h1[text()='Alerts']")).getText();
        System.out.println("text present is " + myText);


    }

}
