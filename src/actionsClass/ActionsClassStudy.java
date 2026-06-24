package actionsClass;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class ActionsClassStudy {
    public static void main(String[] args) throws InterruptedException {
        WebDriver driver = new ChromeDriver();
        driver.get("https://demo.guru99.com/test/simple_context_menu.html");
        driver.manage().window().maximize();
        Thread.sleep(3000);
        WebElement seleniumButton = driver.findElement(By.xpath("(//a[contains(text(),'Selenium')])[1]"));
        // seleniumButton.click(); click by using WebElement Method

        Actions actions = new Actions(driver);

        //moveToElement();-->point mouse at desired element
//        actions.moveToElement(seleniumButton).perform();
//        actions.click().perform();

        actions.moveToElement(seleniumButton).click().build().perform();

        //How to double click
        //  actions.click(seleniumButton).perform();
        WebElement doubleClickButton = driver.findElement(By.xpath("//button[text()='Double-Click Me To See Alert']"));

        //  actions.moveToElement(doubleClickButton).doubleClick().build().perform();
       // actions.doubleClick(doubleClickButton).perform();

        //right click
        WebElement rightClickButton = driver.findElement(By.xpath("//span[text()='right click me']"));
        actions.contextClick(rightClickButton).perform();


    }
}
