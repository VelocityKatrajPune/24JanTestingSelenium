package webElementsMethods;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class IsEnabledStudy {
    public static void main(String[] args) throws InterruptedException {
        WebDriver driver = new ChromeDriver();
        driver.get("https://www.tutorialspoint.com/selenium/practice/radio-button.php");
        driver.manage().window().maximize();
        Thread.sleep(2000);
        WebElement yesButton = driver.findElement(By.cssSelector("input[value=igottwo]"));
        boolean buttonStatus = yesButton.isEnabled();
        System.out.println("Yes button status is " + buttonStatus);
        if (buttonStatus) {
            yesButton.click();
            System.out.println("clicked yesButton");
        } else {
            System.out.println("Unbale to click Yes button, cz is disable");
        }
        System.out.println("==========================================");
        WebElement noButton = driver.findElement(By.cssSelector("input[value=option3]"));
        boolean noButtonStatus = noButton.isEnabled();
        System.out.println("No button status is " + noButtonStatus);
        if (noButtonStatus) {
            noButton.click();
            System.out.println("clicked no button");
        } else {
            System.out.println("Unable to click No button, cz is not enabled");
        }
    }
}
