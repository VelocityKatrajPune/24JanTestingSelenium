package screenshot;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.io.FileHandler;

import java.io.File;
import java.io.IOException;

public class ScreenshotEg1 {
    public static void main(String[] args) throws InterruptedException, IOException {

        int a = 10;
        byte b = (byte) a;

        //byte short int long

        WebDriver driver = new ChromeDriver();
        driver.get("https://www.vctcpune.com/");
        driver.manage().window().maximize();
        Thread.sleep(3000);


        TakesScreenshot screenshot = (TakesScreenshot) driver;
        File source = screenshot.getScreenshotAs(OutputType.FILE);
        System.out.println(source);
        File destination = new File("D:\\VCITY\\Java Class\\24th Jan 26\\screenshot\\sample.png");
        FileHandler.copy(source, destination);

    }
}
