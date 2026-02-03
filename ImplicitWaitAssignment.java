package SeleniumAssignments;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import java.time.Duration;

public class ImplicitWaitAssignment {
    public static void main(String[] args) {
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();

        driver.get("https://syntaxprojects.com/synchronization-waits-homework.php");
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));


        WebElement CheckBox = driver.findElement(By.id("show_text_synchronize_three"));
        CheckBox.click();
        WebElement checkselect = driver.findElement(By.xpath("//input[@value='Option-1']"));
        checkselect.click();
        driver.close();
    }
}
