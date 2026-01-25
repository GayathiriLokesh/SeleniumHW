package SeleniumAssignments;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

import java.util.List;

public class SelectDropDownAssignment {
    public static void main(String[] args) throws InterruptedException {
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://www.syntaxprojects.com/basic-select-dropdown-demo-homework.php");
        WebElement DD = driver.findElement(By.xpath("//select[ @id='fav_fruit_selector']"));
        Select s = new Select(DD);
        s.selectByValue("Pear");
        List<WebElement> alloptions = s.getOptions();
        for (WebElement option : alloptions) {
            System.out.println(option.getText());
        }
        WebElement MS = driver.findElement(By.xpath("//select[ @id='select_multi_hobbies']"));
        Select ms = new Select(MS);
        ms.selectByValue("Traveling");
        ms.selectByValue("Cooking");
        ms.selectByValue("Gardening");
        List<WebElement> options = ms.getAllSelectedOptions();
        for (WebElement opt : options) {
            System.out.println(opt.getText());
        }
        Thread.sleep(1000);
        ms.deselectByValue("Traveling");
        System.out.println("After deselecting");
        List<WebElement> remainingoptions = ms.getAllSelectedOptions();
        for (WebElement opts : remainingoptions) {
            System.out.println(opts.getText());
        }
        driver.close();

    }
}




