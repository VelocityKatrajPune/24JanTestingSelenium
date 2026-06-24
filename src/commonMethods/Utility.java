package commonMethods;

import com.google.j2objc.annotations.WeakOuter;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.io.FileHandler;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Properties;

public class Utility {

    //common method to read data from properties file
    public static String readDataFromPropertiesFile(String key) throws IOException {
        FileInputStream myFile = new FileInputStream("C:\\Users\\yogendra\\IdeaProjects\\24JanTestingSelenium\\application.properties");
        Properties properties = new Properties();
        properties.load(myFile);
        System.out.println("reading data from properties file " + key);
        String value = properties.getProperty(key);
        return value;
    }


    public static String readDataFromExcel(int row, int cell) throws IOException {
        FileInputStream myFile = new FileInputStream("D:\\VCITY\\Java Class\\24th Jan 26\\test.xlsx");
        String value = WorkbookFactory.create(myFile).getSheet("Sheet5").getRow(row).getCell(cell).getStringCellValue();
        System.out.println("Reading data from excel sheet row " + row + " cell " + cell);
        return value;
    }

    public static void takeScreenShot(WebDriver driver, String fileName) throws IOException {
        String timeStamp = new SimpleDateFormat("yyyy_MM_dd_HH_mm_ss").format(new Date());
        File src = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
        File dest = new File("./screenshotEvidences/" + fileName + timeStamp + ".png");
        System.out.println("screenshot taken, saved at " + dest);
        FileHandler.copy(src, dest);
    }
}
