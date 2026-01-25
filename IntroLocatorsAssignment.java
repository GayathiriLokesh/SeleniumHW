package SeleniumAssignments;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class IntroLocatorsAssignment {
    public static void main(String[] args) throws InterruptedException {
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://www.syntaxprojects.com/locator-homework.php");
        WebElement name = driver.findElement(By.id("fullName"));
        name.sendKeys("John Smith");
        WebElement email = driver.findElement(By.name("yourEmail"));
        email.sendKeys("JohnSmith@gmail.com");
        WebElement clientName=driver.findElement(By.id("clientNameId"));
        clientName.sendKeys("ABC Groups");
        WebElement clientID=driver.findElement(By.id("ClientId"));
        clientID.sendKeys("1234");
        WebElement clientFeedback=driver.findElement(By.name("Clientfeedback"));
        clientFeedback.sendKeys("Good!");
        WebElement projectName=driver.findElement(By.id("ProjectNameId"));
        projectName.sendKeys("ABC Group HR Management");
        WebElement ProjectDeadline =driver.findElement(By.name("ProjectTime"));
        ProjectDeadline.sendKeys("1/30/2026");
        WebElement currentAddress = driver.findElement(By.name("CurrentAddress"));
        currentAddress.sendKeys("6546,Eagle Drive");
        WebElement permanentAddress = driver.findElement(By.name("PermanentAddress"));
        permanentAddress.sendKeys("345,King Blvd");
        WebElement Link = driver.findElement(By.partialLinkText("Click"));
        Link.click();
        WebElement submit = driver.findElement(By.id("btn-submit"));
        submit.click();
        Thread.sleep(4000);
        driver.quit();
    }
}
