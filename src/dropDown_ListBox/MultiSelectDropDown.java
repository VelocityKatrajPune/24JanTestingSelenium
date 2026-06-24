package dropDown_ListBox;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class MultiSelectDropDown {
    public static void main(String[] args) throws InterruptedException {
        WebDriver driver = new ChromeDriver();
        driver.get("https://demoqa.com/select-menu");
        driver.manage().window().maximize();
        Thread.sleep(3000);
        WebElement multiSelectDropDown = driver.findElement(By.name("cars"));
        Select select = new Select(multiSelectDropDown);
        //check if multiselect?
        System.out.println("Multi select status is " + select.isMultiple());

        select.selectByIndex(3);//audi
        Thread.sleep(300);
        select.selectByValue("volvo");//volvo
        Thread.sleep(300);
        select.selectByVisibleText("Opel");
        Thread.sleep(3000);
        // select.deselectAll();

//        select.deselectByVisibleText("Opel");
//        select.deselectByIndex(3);
//        select.deselectByValue("volvo");

        String firstSelectedOption = select.getFirstSelectedOption().getText();
        System.out.println("1st selected option is " + firstSelectedOption);
    }
}
