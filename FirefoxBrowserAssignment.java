package SeleniumAssignments;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

public class FirefoxBrowserAssignment {
    public static void main(String[] args) {
        WebDriver driver = new FirefoxDriver();
        driver.manage().window().maximize();
        driver.get("https://www.syntaxprojects.com/");
        System.out.println("Current URL: "+driver.getCurrentUrl());
        System.out.println("Title: "+driver.getTitle());
        driver.close();
    }
}
