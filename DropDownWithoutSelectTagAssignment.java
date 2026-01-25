package SeleniumAssignments;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

import java.util.List;

public class DropDownWithoutSelectTagAssignment {
    public static void main(String[] args) throws InterruptedException {
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://www.syntaxprojects.com/no-select-tag-dropdown-demo-homework.php");
        WebElement DD = driver.findElement(By.xpath("//div[@id='dream_fruits']"));
        DD.click();
        List<WebElement> alloptions = driver.findElements(By.xpath("//ul[@class='dropdown-menu single-dropdown-menu']/li/a"));
        for (WebElement option : alloptions) {
            String fruitName = option.getText();
            if (fruitName.equals("Mango")) {
                option.click();
            }
        }
        Thread.sleep(1000);
        WebElement DDH = driver.findElement(By.xpath("//div[@id='favorite_hobbies']"));
        DDH.click();
        List<WebElement> Hobbiesoptions = driver.findElements(By.xpath("//ul[@class='dropdown-menu multi-dropdown-menu']/li/a"));
        for (WebElement Hobby : Hobbiesoptions) {
            String HobbyName = Hobby.getText();
            if (HobbyName.equals("Reading")) {
                Hobby.click();
            }
        }
        Thread.sleep(1000);
        driver.close();

    }
}




