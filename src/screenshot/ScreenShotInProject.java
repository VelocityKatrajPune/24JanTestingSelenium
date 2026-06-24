package screenshot;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.io.FileHandler;

import java.io.File;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Date;

public class ScreenShotInProject {
    public static void main(String[] args) throws InterruptedException, IOException {
        WebDriver driver = new ChromeDriver();
        driver.get("https://www.vctcpune.com/");
        driver.manage().window().maximize();
        Thread.sleep(3000);

        String timeStamp = new SimpleDateFormat("yyyy_MM_dd_HH_mm_ss").format(new Date());

        TakesScreenshot screenshot = (TakesScreenshot) driver;
        File source = screenshot.getScreenshotAs(OutputType.FILE);

        //File destination = new File("C:\\Users\\yogendra\\IdeaProjects\\24JanTestingSelenium\\screenshotEvidences\\Test" + timeStamp + ".png");
        File destination= new File("./screenshotEvidences/"+"test"+timeStamp+".png");
        System.out.println("your screenshot saved at " + destination);
        FileHandler.copy(source, destination);


    }
}
