package SeleniumAssignments;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import java.util.List;

public class CheckBoxAssignment {
    public static void main(String[] args) throws InterruptedException {
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://www.syntaxprojects.com/basic-checkbox-demo-homework.php");
        WebElement NewsCB = driver.findElement(By.xpath("//input[@id='newsletter']"));
        if (NewsCB.isEnabled()) {
            NewsCB.click();
        }
        List<WebElement> HobbiesCB = driver.findElements(By.xpath("//input[@class='cb-element']"));
        for (WebElement Hobbycb : HobbiesCB) {
            if (Hobbycb.getAttribute("value").equals("reading") ||
                    Hobbycb.getAttribute("value").equals("cooking")) {
                Hobbycb.click();
            }
        }
        WebElement MusicCB = driver.findElement(By.xpath("//input[@value='Music']"));
        WebElement SupportCB = driver.findElement(By.xpath("//input[@value='Support']"));
        if (!MusicCB.isDisplayed() && !SupportCB.isDisplayed()) {
            driver.findElement(By.xpath("//button[@id='toggleCheckboxButtons']")).click();
            Thread.sleep(1000);
        }
        if (!MusicCB.isSelected()) {
            MusicCB.click();
        }
        WebElement preferenceCB = driver.findElement(By.xpath("//input[@value='Receive-Notifications']"));
        if (!preferenceCB.isEnabled()) {
            driver.findElement(By.xpath("//button[ @id='enabledcheckbox']")).click();
            preferenceCB.click();
        }
        driver.close();
    }
}

