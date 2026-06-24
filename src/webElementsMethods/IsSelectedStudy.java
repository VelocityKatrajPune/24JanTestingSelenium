package webElementsMethods;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class IsSelectedStudy {
    public static void main(String[] args) throws InterruptedException {
        WebDriver driver = new ChromeDriver();
        driver.get("https://rahulshettyacademy.com/AutomationPractice/");
        driver.manage().window().maximize();
        Thread.sleep(3000);
        WebElement checkBoxOption1 = driver.findElement(By.cssSelector("input#checkBoxOption1"));
        //if checkBox is selected -->display msg check box is selected
        //else--> check the check box, validate isSelected or not then Display msg
        checkBoxOption1.click();
        if (checkBoxOption1.isSelected()) {
            System.out.println("checkBox is already selected");
        } else {
          //  checkBoxOption1.click();
            if (checkBoxOption1.isSelected()) {
                System.out.println("checkBox is now selected");
            } else {
                System.out.println("checkBox is still not selected");
            }

        }


    }
}
