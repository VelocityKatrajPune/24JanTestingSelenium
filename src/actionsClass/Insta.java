package actionsClass;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;

public class Insta {
    public static void main(String[] args) throws InterruptedException {

        WebDriver driver = new ChromeDriver();

        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

        driver.get("https://www.instagram.com/accounts/emailsignup/");

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));

        // Open Month Dropdown
        WebElement monthDropdown = driver.findElement(
                By.xpath("//span[text()='Month']")
        );

        Actions act = new Actions(driver);

        act.moveToElement(monthDropdown).click().perform();

        Thread.sleep(2000);

        // Get ONLY visible month options
        List<WebElement> months = driver.findElements(
                By.xpath("//div[@role='option' and not(contains(@style,'display: none'))]")
        );

        for (WebElement m : months) {

            String month = m.getText().trim();

            if (!month.isEmpty()) {

                System.out.println(month);

                if (month.equals("January")) {

                    m.click();

                    System.out.println("Selected Month : " + month);

                    break;
                }
            }

            Thread.sleep(3000);

            driver.quit();
        }
    }
}
