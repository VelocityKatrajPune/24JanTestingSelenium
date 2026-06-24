package findElments;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import java.util.List;

public class UnorderedList {
    public static void main(String[] args) throws InterruptedException {
        WebDriver driver = new ChromeDriver();
        driver.get("https://www.google.com/");
        driver.manage().window().maximize();
        Thread.sleep(1000);
        driver.findElement(By.name("q")).sendKeys("mic");
        Thread.sleep(200);
        List<WebElement> searchResults = driver.findElements(By.xpath("(//ul[@class='G43f7e'])[1]/li"));
        for (WebElement sr : searchResults) {
            System.out.println(sr.getText());
        }
        String expectedResult = "michael movie";
        for (WebElement sr : searchResults)//10-->3
        {
            if (sr.getText().equals(expectedResult)) {
                sr.click();
                break;
            }
        }

    }
}
