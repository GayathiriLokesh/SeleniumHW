package SeleniumAssignments;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;

public class DynamicTables {
    public static void main(String[] args) {
        WebDriver driver=new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("http://54.198.61.50/web/index.php/auth/login");
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
        driver.findElement(By.name("username")).sendKeys("hrm_user");
        driver.findElement(By.name("password")).sendKeys("Hrm_user@123");
        driver.findElement(By.xpath("//button[@type='submit']")).click();
        WebDriverWait wait=new WebDriverWait(driver,Duration.ofSeconds(15));
        driver.findElement(By.xpath("//span[text()='PIM']")).click();
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector(".oxd-table-body")));
        List<WebElement> allIds=driver.findElements(By.xpath("//div[@role='row']/div[@role='cell'][2]"));

        boolean notFound=true;
        while(notFound){
            int count=1;
            for(WebElement Id:allIds){
                String ID=Id.getText();
                if(ID.equals("0945")){
                    WebElement checkbox=driver.findElement(By.xpath("" +
                            "(//div[@role='cell']//i[@class='oxd-icon bi-check oxd-checkbox-input-icon'])["+count+"]"));
                    wait.until(ExpectedConditions.elementToBeClickable(checkbox));
                    checkbox.click();
                    WebElement deleteIcon=driver.findElement(By.xpath
                            ("(//i[@class='oxd-icon bi-trash'])["+count+"]"));
                    wait.until(ExpectedConditions.elementToBeClickable(deleteIcon));
                    deleteIcon.click();
                    WebElement deletePopup=driver.findElement(By.xpath("//div[contains(@class,'orangehrm-modal-footer')]//button[contains(normalize-space(.),'Delete')]"));
                    wait.until(ExpectedConditions.elementToBeClickable(deletePopup));
                    deletePopup.click();
                    notFound=false;

                }
                count++;
            }
            if(notFound){
                WebElement nextBtn=driver.findElement(By.xpath("//i[@class='oxd-icon bi-chevron-right']"));
                if (!nextBtn.isEnabled()) {
                    System.out.println("Reached last page. Employee ID not found: ");
                    break;
                }
                //wait for page change
                WebElement firstRow = allIds.get(0);
                nextBtn.click();
                wait.until(ExpectedConditions.stalenessOf(firstRow));

            }

        }
        driver.close();

    }
}
