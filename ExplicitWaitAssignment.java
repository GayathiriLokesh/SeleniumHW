package SeleniumAssignments;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class ExplicitWaitAssignment {
    public static void main(String[] args) {
        WebDriver driver=new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://syntaxprojects.com/synchronization-explicit-wait-homework.php");
        WebDriverWait wait=new WebDriverWait(driver, Duration.ofSeconds(20));
        WebElement textButton= driver.findElement(By.xpath("//button[@id='changetext_button']"));
        textButton.click();
        wait.until(ExpectedConditions.textToBe(By.id("headingtext"),"Ssyntaxtechs"));
        System.out.println(driver.findElement(By.id("headingtext")).getText());

        WebElement enableElement= driver.findElement(By.xpath("//button[@id='enable_button']"));
        enableElement.click();
        wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//button[text()='Button']")));
        driver.findElement(By.xpath("//button[text()='Button']")).click();

        WebElement CheckboxClick= driver.findElement(By.xpath("//button[@id='checkbox_button']"));
        CheckboxClick.click();
        wait.until(ExpectedConditions.elementToBeSelected(By.id("checkbox")));
        System.out.println("Is the checkbox selected? "+driver.findElement(By.id("checkbox")).isSelected());
        driver.close();
    }
}
