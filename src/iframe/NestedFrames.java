package iframe;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class NestedFrames {
    public static void main(String[] args) throws InterruptedException {
        WebDriver driver = new ChromeDriver();
        driver.get("https://demoqa.com/nestedframes");
        driver.manage().window().maximize();
        Thread.sleep(3000);

        //switching selenium focus from nain page to parent frame
        driver.switchTo().frame("frame1");
        String parentFrameText = driver.findElement(By.xpath("//body[contains(text(),'Parent frame')]")).getText();
        System.out.println("parentFrameText is " + parentFrameText);

        //switching selenium focus from parent frame to child frame
        driver.switchTo().frame(driver.findElement(By.xpath("//iframe[@srcdoc='<p>Child Iframe</p>']")));
        String childFrameText = driver.findElement(By.xpath("//p[text()='Child Iframe']")).getText();
        System.out.println("childFrameText is " + childFrameText);

        //switching child frame to main page
        //option1 -->direct to main page--> defaultContent()
        //  driver.switchTo().defaultContent();
        //option2-->parentFrame
        driver.switchTo().parentFrame();//parent frame
        driver.switchTo().parentFrame();//main page
        String mainPageText = driver.findElement(By.xpath("//h1[text()='Nested Frames']")).getText();
        System.out.println("Main page text is " + mainPageText);


    }
}
