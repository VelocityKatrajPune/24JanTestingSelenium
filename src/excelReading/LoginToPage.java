package excelReading;

import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;

public class LoginToPage {
    public static void main(String[] args) throws IOException, InterruptedException {
        FileInputStream myFile = new FileInputStream("D:\\VCITY\\Java Class\\24th Jan 26\\test.xlsx");
        Workbook myWorkBook = WorkbookFactory.create(myFile);
        Cell myCell;
        Sheet mySheet = myWorkBook.getSheet("Sheet5");
        WebDriver driver = new ChromeDriver();
        driver.get("https://www.tutorialspoint.com/selenium/practice/selenium_automation_practice.php");
        driver.manage().window().maximize();
        Thread.sleep(3000);
        WebElement nameField = driver.findElement(By.cssSelector("#name"));
        WebElement emailIDField = driver.findElement(By.cssSelector("#email"));
        WebElement mobileNumField = driver.findElement(By.cssSelector("#mobile"));

        nameField.sendKeys(mySheet.getRow(0).getCell(0).getStringCellValue());
        emailIDField.sendKeys(mySheet.getRow(1).getCell(0).getStringCellValue());
        mobileNumField.sendKeys(mySheet.getRow(2).getCell(0).getStringCellValue());


    }
}
