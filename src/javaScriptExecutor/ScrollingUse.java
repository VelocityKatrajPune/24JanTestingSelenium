package javaScriptExecutor;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class ScrollingUse {
    public static void main(String[] args) throws InterruptedException {
        WebDriver driver = new ChromeDriver();
        driver.get("https://poi.apache.org/");
        driver.manage().window().maximize();
        Thread.sleep(5000);
        JavascriptExecutor js = (JavascriptExecutor) driver;
        //by amount-->x, y
        //
        // js.executeScript("window.scrollBy(0,300);");
//        js.executeScript("window.scrollBy(10,1770)");
//        Thread.sleep(5000);
//        js.executeScript("window.scrollBy(10,-400)");
        //scrollIntoView--> scrollToElement from Actions class
        WebElement refElement = driver.findElement(By.xpath("//h3[contains(text(),'Why')]"));
        js.executeScript("arguments[0].scrollIntoView(true)", refElement);
    }
}
