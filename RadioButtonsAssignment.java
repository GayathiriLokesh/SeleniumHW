package SeleniumAssignments;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import java.util.List;

public class RadioButtonsAssignment {

        public static void main(String[] args) throws InterruptedException {
            WebDriver driver=new ChromeDriver();
            driver.manage().window().maximize();
            driver.get("https://www.syntaxprojects.com/basic-radiobutton-demo-homework.php");
            WebElement JuiceRB=driver.findElement(By.xpath("//input[@value='Juice']"));
            JuiceRB.click();
            List<WebElement> workEnv=driver.findElements(By.xpath("//input[@name='working_enviroment']"));
            for(WebElement env:workEnv)
            {
                if(env.getAttribute("value").equals("hybrid")){
                    env.click();
                }
            }
            WebElement springRB =driver.findElement(By.xpath("//input[@value='spring']"));
            if(!springRB.isEnabled()){
                driver.findElement(By.xpath("//button[@id='enabledFruitradio']")).click();
                springRB.click();
            }
            WebElement winterRB=driver.findElement(By.xpath("//input[@value='winter']"));
            if(!winterRB.isDisplayed()){
                driver.findElement(By.xpath("//button[@id='showRadioButtons']")).click();
                System.out.println("Is winter button displayed? "+winterRB.isDisplayed());
            }
            WebElement lunchRB=driver.findElement(By.xpath("//input[@value='lunch']"));
            lunchRB.click();
            driver.close();


        }
    }


