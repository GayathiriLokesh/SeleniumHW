package SeleniumAssignments;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class WebElementCmdsAssignment {
    public static void main(String[] args) {
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://www.syntaxprojects.com/selenium_commands_selector-homework.php");
        WebElement textdisplay=driver.findElement(By.xpath("//div[@id='textattr']"));
        System.out.println(textdisplay.getText());
        WebElement radiobutton1=driver.findElement(By.xpath("//input[@value='music_festival']"));
        System.out.println("Is radio button1 enabled? "+radiobutton1.isEnabled());
        radiobutton1.click();
        WebElement radiobutton2=driver.findElement(By.xpath("//input[@value='tech_talk']"));
        System.out.println("Is radio button2 enabled? "+radiobutton2.isEnabled());
        WebElement showOption = driver.findElement(By.cssSelector("button.btn.btn-default"));
        showOption.click();
        WebElement radiobutton3=driver.findElement(By.xpath("//input[@value='art_exhibition']"));
        //System.out.println("Is radio button3 enabled? "+radiobutton2.isDisplayed());
        if(radiobutton3.isDisplayed()){
            radiobutton3.click();
        }
        WebElement msg = driver.findElement(By.cssSelector("div#hidden_message"));
        System.out.println(msg.getAttribute("title"));
        WebElement CheckBox1 = driver.findElement(By.xpath("//input[@name='CheckboxFirst']"));
        if(CheckBox1.isEnabled()){
        CheckBox1.click();}
        WebElement CheckBox2 = driver.findElement(By.xpath("//input[@name='disabledCheckbox']"));
        if(!CheckBox2.isEnabled()){
            System.out.println("CheckBox2 is disabled");
        }
        WebElement inputField= driver.findElement(By.xpath("//input[@name='inputField']"));
        inputField.clear();
        inputField.sendKeys("here is the custom text entered");
        driver.close();
    }
}
