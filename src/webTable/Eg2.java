package webTable;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import java.util.List;

public class Eg2 {
    public static void main(String[] args) {
        WebDriver driver = new ChromeDriver();
        driver.get("https://rahulshettyacademy.com/AutomationPractice/");
        driver.manage().window().maximize();

        //num of rows  cols
        int numOfRows = driver.findElements(By.xpath("//*[@name='courses']/tbody/tr")).size();
        int numOfCols = driver.findElements(By.xpath("//*[@name='courses']/tbody/tr[1]/th")).size();

        //read complete col

        //approach 1st using for loop
        for (int i = 1; i <= numOfRows; i++)//1,2
        {
            if (i == 1) {
                String value = driver.findElement(By.xpath("//*[@name='courses']/tbody/tr[1]/th[3]")).getText();
                System.out.println(value);
                continue;
            }
            String value = driver.findElement(By.xpath("//*[@name='courses']/tbody/tr[" + i + "]/td[3]")).getText();
            System.out.println(value);
        }
        System.out.println("=============");
        //approach 2nd using for each loop

        List<WebElement> col3 = driver.findElements(By.xpath("//*[@name='courses']/tbody/tr/td[3]"));
        for (WebElement c : col3) {
            System.out.println(c.getText());
        }
    }
}
