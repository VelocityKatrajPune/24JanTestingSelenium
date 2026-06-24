package commonMethods;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import java.io.IOException;

public class TutorialPointTest {
    public static void main(String[] args) throws IOException {
        WebDriver driver = new ChromeDriver();
        driver.get(Utility.readDataFromPropertiesFile("url"));
        driver.manage().window().maximize();
        //name
        WebElement name = driver.findElement(By.cssSelector("#name"));
        //email
        WebElement email = driver.findElement(By.cssSelector("#email"));
        //mobile
        WebElement mobile = driver.findElement(By.cssSelector("#mobile"));


        name.sendKeys(Utility.readDataFromExcel(0, 0));
        email.sendKeys(Utility.readDataFromExcel(1, 0));
        mobile.sendKeys(Utility.readDataFromExcel(2, 0));

        Utility.takeScreenShot(driver, "TutorialPoint_SS");


    }
}
