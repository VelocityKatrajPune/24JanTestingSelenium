package dropDown_ListBox;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

import java.util.List;

public class DropDownStudy1 {
    public static void main(String[] args) throws InterruptedException {
        WebDriver driver = new ChromeDriver();
        driver.get("https://www.tutorialspoint.com/selenium/practice/selenium_automation_practice.php");
        driver.manage().window().maximize();
        Thread.sleep(3000);
        //1.Identify the dropdown and store it in a reference variable.
        WebElement stateDropDown = driver.findElement(By.id("state"));

        //2.Create an object of Select class and pass ref WebElement as parameter
        Select select = new Select(stateDropDown);

        //3.
        select.selectByVisibleText("Rajasthan");
        Thread.sleep(3000);
        select.selectByValue("Haryana");
        Thread.sleep(3000);
        select.selectByIndex(2);//UP
//to check whether the drop is multi selectable or not?
        System.out.println(select.isMultiple());
        System.out.println("=======================");
        //to get all available options from dropdown
        List<WebElement> allOptions = select.getOptions();
        for (WebElement a : allOptions) {
            System.out.println(a.getText());
        }

    }
}
