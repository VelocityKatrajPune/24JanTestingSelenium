package setSizeSetPoisition;

import org.openqa.selenium.Point;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class SetPositionUse {
    public static void main(String[] args) throws InterruptedException {
        WebDriver driver = new ChromeDriver();
        driver.get("https://www.vctcpune.com/");
        Point browserPosition = driver.manage().window().getPosition();
        System.out.println(browserPosition);
        //how to set browser position
        Point point = new Point(480, 70);
        Thread.sleep(5000);
        driver.manage().window().setPosition(point);

    }
}
