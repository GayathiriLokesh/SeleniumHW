package SeleniumAssignments;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class RelativeXpathAssignment {
    public static void main(String[] args) throws InterruptedException {
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://www.syntaxprojects.com/Xpath-homework.php");
       WebElement Hobbies=driver.findElement(By.xpath("//input[@name='yourHobbies']"));
        Hobbies.sendKeys("Reading,Hiking");
        driver.findElement(By.xpath("//button[text()='Click Here']")).click();
        WebElement movies= driver.findElement(By.xpath("//input[@name='favoriteMovies']"));
        movies.sendKeys("Harry Potter, Lord of the Rings");
        driver.findElement(By.xpath("//label[contains(text(),'Doloribus ')]"));
        WebElement city=driver.findElement(By.xpath("//input[@id='yourCity']"));
        city.sendKeys("Dallas");
        driver.findElement(By.xpath("(//input[@type='email'])[1]"))
                .sendKeys("john@gmail.com");
        driver.findElement(By.xpath("(//input[@type='email'])[2]"))
                .sendKeys("abcgroups@trade.org");
        driver.findElement(By.xpath("(//input[@type='email'])[3]"))
                .sendKeys("john_tester@gmail.com");
        WebElement clientName=driver.findElement(By.xpath("//input[@class='form-control' and @data-detail='one']"));
        clientName.sendKeys("ABC Healthcare");
        WebElement clientID=driver.findElement(By.xpath("//input[@class='form-control' and @data-detail='two']"));
        clientID.sendKeys("ABC123");
        WebElement StreetNo=driver.findElement(By.xpath("//input[@name='StreetNo']"));
        StreetNo.sendKeys("234 Duke st");
        WebElement HouseNo=driver.findElement(By.xpath("//input[@name='HouseNo']"));
        HouseNo.sendKeys("25");
        Thread.sleep(4000);
        driver.quit();
    }
}
