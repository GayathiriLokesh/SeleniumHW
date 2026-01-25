package SeleniumAssignments;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class AdvancedXpathAssignment {
    public static void main(String[] args) {
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://www.syntaxprojects.com/advanceXpath-homework.php");
        driver.findElement(By.xpath("//input[@id='least-favorite']" +
                "/preceding-sibling::input[2]")).sendKeys("The Holes");
        driver.findElement(By.xpath("//input[@id='least-favorite']" +
                "/preceding-sibling::input[1]")).sendKeys("Graphic Novels");
        driver.findElement(By.xpath("//input[@id='least-favorite']"))
                .sendKeys("The Comics");
        driver.findElement(By.xpath("//input[@id='favouriteBook']"))
                .sendKeys("How to Kill a Mocking Bird");
        driver.findElement(By.xpath("//input[@id='favouriteBook']/following-sibling::input[1]"))
                .sendKeys("Wonder");
        driver.findElement(By.xpath("//input[@id='favouriteBook']/following-sibling::input[2]"))
                .sendKeys("Harry Potter");
        driver.findElement(By.xpath("//div[@id='familyTree']/child::input[1]"))
                .sendKeys("GP");
        driver.findElement(By.xpath("//div[@id='familyTree']/child::input[2]"))
                .sendKeys("P");
        driver.findElement(By.xpath("//div[@id='familyTree']/child::input[3]"))
                .sendKeys("C");
        driver.close();
    }
}
