package actionsClass;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

import java.util.List;

public class KeyBoardActions1 {
    public static void main(String[] args) throws InterruptedException {

        WebDriver driver = new ChromeDriver();
        driver.get("https://www.instagram.com/accounts/emailsignup/");
        driver.manage().window().maximize();
        Thread.sleep(3000);
        WebElement mobileNumberField = driver.findElement(By.xpath("//input[@id='_r_8_']"));

        Actions actions= new Actions(driver);
       // mobileNumberField.sendKeys("8888888888");
        actions.sendKeys(mobileNumberField,"8888888888").perform();
        Thread.sleep(1000);
        WebElement monthField = driver.findElement(By.cssSelector("div#_r_f_"));
      monthField.click();;
        for (int i=1;i<=8;i++){
            Thread.sleep(1000);
            actions.sendKeys(Keys.ARROW_DOWN).perform();
           // Thread.sleep(1000);
           // String text=    monthField.findElement(By.xpath("//div[@id='_r_g_']/div")).getText();
           // String text = monthField.getAttribute("textContent");
           // System.out.println(text);

        }
       actions.sendKeys( Keys.ENTER).perform();



       // actions.sendKeys(monthField,Keys.ENTER)

        List<WebElement> allMonths = monthField.findElements(By.xpath("//div[@id='_r_g_']/div"));
//
//        for(WebElement am:allMonths)
//        {
//            String eachMonth = am.getAttribute("textContent");
//            if (eachMonth.equals("December"))
//            {
//                actions.sendKeys(monthField,Keys.ENTER);
//                break;
//            }
//            System.out.println(eachMonth);
//        }
    }
}
