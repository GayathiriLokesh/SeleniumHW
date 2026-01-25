package SeleniumAssignments;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class IframesAssignment {
    public static void main(String[] args) {
        WebDriver driver=new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://www.syntaxprojects.com/handle-iframe-homework.php");
        driver.switchTo().frame("dropdown-iframe");
        driver.switchTo().frame("checkbox-iframe");
        WebElement ageCheckbox = driver.findElement(By.className("cb1-element"));
        ageCheckbox.click();
        driver.switchTo().parentFrame();
        WebElement cityDropdown = driver.findElement(By.id("cities"));
        Select s = new Select(cityDropdown);
        s.selectByValue("Dallas");
        driver.switchTo().defaultContent();
        driver.switchTo().frame("textfield-iframe");
        WebElement userName = driver.findElement(By.name("Username"));
        userName.sendKeys("gayusmec");
        driver.close();
    }
}
