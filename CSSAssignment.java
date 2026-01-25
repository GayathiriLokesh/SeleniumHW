package SeleniumAssignments;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class CSSAssignment {
    public static void main(String[] args) {
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://www.syntaxprojects.com/cssSelector-homework.php");
        WebElement userID=driver.findElement(By.cssSelector("input[id='UserID']"));
        userID.sendKeys("A123");
        WebElement userName=driver.findElement(By.cssSelector("input#UserName"));
        userName.sendKeys("John");
        WebElement Intro=driver.findElement(By.cssSelector("input[name='LectureIntro']"));
        Intro.sendKeys("CSS");
        WebElement Feedback1=driver.findElement(By.cssSelector("input.form-control.feedbackBox1"));
        Feedback1.sendKeys("Good work!");
        WebElement Feedback2=driver.findElement(By.cssSelector("input.form-control.feedbackBox2"));
        Feedback2.sendKeys("UI needs to be improved");
        WebElement ClientID=driver.findElement(By.cssSelector("input[name*='Client']"));
        ClientID.sendKeys("C234");
        WebElement email=driver.findElement(By.cssSelector("input[name^='em']"));
        email.sendKeys("abccorp@trade.org");
        WebElement courseTopic=driver.findElement(By.cssSelector("input[name$='pic']"));
        courseTopic.sendKeys("Selenium");
        driver.close();
    }
}
