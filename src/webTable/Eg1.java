package webTable;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import java.util.List;

public class Eg1 {
    public static void main(String[] args) {
        WebDriver driver = new ChromeDriver();
        driver.get("https://rahulshettyacademy.com/AutomationPractice/");
        driver.manage().window().maximize();

        //course table--> no of rows? No of col?
        int numOfRows = driver.findElements(By.xpath("//*[@name='courses']/tbody/tr")).size();

        int numOfCols = driver.findElements(By.xpath("//*[@name='courses']/tbody/tr[1]/th")).size();

        System.out.println("Num of rows in table are " + numOfRows);
        System.out.println("Num of cols in table are " + numOfCols);

// read single data
//        String myData = driver.findElement(By.xpath("//*[@name='courses']/tbody/tr[9]/td[2]")).getText();
//        System.out.println(myData);

        //read single row
        // 1st approach to read whole row
        for (int i = 1; i <= numOfCols; i++)//1,2,3
        {
            String value = driver.findElement(By.xpath("//*[@name='courses']/tbody/tr[9]/td[" + i + "]")).getText();
            System.out.print(" " + value + " |");
        }
        System.out.println();

        //2nd approach to whole row
        List<WebElement> row9 = driver.findElements(By.xpath("//*[@name='courses']/tbody/tr[9]/td"));
        for (WebElement r : row9) {
            System.out.print(" " + r.getText() + " |");
        }
    }
}
