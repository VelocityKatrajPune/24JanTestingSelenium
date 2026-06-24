package webElementsMethods;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class WebElementMethodGetText {
    public static void main(String[] args) throws InterruptedException {
        String expectedText = "New Student Registration Form";
        WebDriver driver = new ChromeDriver();
        driver.get("https://www.tutorialspoint.com/selenium/practice/selenium_automation_practice.php");
        driver.manage().window().maximize();
        Thread.sleep(2000);
        WebElement myElement = driver.findElement(By.xpath("//h1[contains(text(),'Registration')]"));
        String actualText = myElement.getText();
        System.out.println("text is " + actualText);

        if (expectedText.equals(actualText)) {
            System.out.println("text matching, TC PASSED");
        } else {
            System.out.println("text  not matching, TC FAILED");
        }


        ;
    }
}
