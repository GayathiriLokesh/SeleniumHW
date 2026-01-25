package SeleniumAssignments;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import java.util.Set;

public class WindowHandlesAssignment {
    public static void main(String[] args) throws InterruptedException {
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://www.syntaxprojects.com/window-popup-modal-demo-homework.php");
        String parentHandle = driver.getWindowHandle();
        WebElement btn1WH = driver.findElement(By.xpath("//a[text()='Open B1 Page ']"));
        WebElement btn2WH = driver.findElement(By.xpath("//a[text()=' Open B2 Page ']"));
        btn1WH.click();
        Thread.sleep(2000);
        btn2WH.click();
        Thread.sleep(2000);
        Set<String> handles = driver.getWindowHandles();
        for (String handle : handles) {
            if (!handle.equals(parentHandle)) {
                driver.switchTo().window(handle);
                String text = driver.findElement(By.tagName("h2")).getText();
                System.out.println("Window Text for page "+driver.getCurrentUrl()+" :" +text);
                driver.close();
            }
        }
        driver.switchTo().window(parentHandle);
        driver.close();
    }
}
