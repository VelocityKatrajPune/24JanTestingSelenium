package webDriverMethods;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class WebDriverMethodsStudy {
    public static void main(String[] args) throws InterruptedException {
        WebDriver driver = new ChromeDriver();
        driver.get("https://www.naukri.com/");
        Thread.sleep(3000);
       //  driver.close();
//        driver.manage().window().maximize();
//        Thread.sleep(3000);
//        driver.manage().window().minimize();
        //     driver.navigate().to("https://www.google.com/");
//        Thread.sleep(3000);
//        driver.navigate().back();
//        Thread.sleep(3000);
//        driver.navigate().forward();
//        driver.navigate().refresh();

        String title = driver.getTitle();
        System.out.println("title of webpage is " + title);

        String url = driver.getCurrentUrl();
        System.out.println("current url is "+url);

    }
}
