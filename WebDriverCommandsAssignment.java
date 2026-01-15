package SeleniumAssignments;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

public class WebDriverCommandsAssignment {
    public static void main(String[] args) {
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://www.google.com");
        System.out.println("Title Page: "+driver.getTitle());
        driver.navigate().to("https://www.syntaxprojects.com/");
        System.out.println("Title Page: "+driver.getTitle());
        driver.navigate().back();
        driver.navigate().refresh();
        driver.quit();
    }
}
