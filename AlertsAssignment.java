package SeleniumAssignments;
import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;


public class AlertsAssignment {
    public static void main(String[] args) throws InterruptedException {
        WebDriver driver=new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://www.syntaxprojects.com/javascript-alert-box-demo-homework.php");
        WebElement birthdayAlert=driver.findElement(By.xpath("//Button[@onclick='myAlertFunction()']"));
        birthdayAlert.click();
        Thread.sleep(1000);
        Alert alert=driver.switchTo().alert();
        alert.accept();
        WebElement deleteAlert=driver.findElement(By.xpath("//Button[@onclick='myConfirmFunction()']"));
        deleteAlert.click();
        Thread.sleep(1000);
        alert.dismiss();
        System.out.println(driver.findElement(By.xpath("//p[@id='confirm-demo']")).getText());
        WebElement nameAlert=driver.findElement(By.xpath("//Button[@onclick='myPromptFunction()']"));
        nameAlert.click();
        alert.sendKeys("John");
        alert.accept();
       // System.out.println(alert.getText());
        System.out.println(driver.findElement(By.xpath("//p[@id='prompt-demo']")).getText());
        driver.close();
    }
}
