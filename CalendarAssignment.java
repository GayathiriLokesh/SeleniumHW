package SeleniumAssignments;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;

public class CalendarAssignment {

    public static void dateSelection(WebDriver driver, By calendarPath, String month, String year, String date) {

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        driver.findElement(calendarPath).click();
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("ui-datepicker-div")));

        boolean notFound = true;

        while (notFound) {

            String displayedMonth = driver.findElement(By.className("ui-datepicker-month")).getText().trim();
            String displayedYear  = driver.findElement(By.className("ui-datepicker-year")).getText().trim();

            //  If month & year match, click the day
            if (displayedMonth.equalsIgnoreCase(month) && displayedYear.equals(year)) {

                List<WebElement> allDates = driver.findElements(By.xpath(
                        "//table[contains(@class,'ui-datepicker-calendar')]//td[not(contains(@class,'ui-datepicker-other-month'))]/a"
                ));

                for (WebElement day : allDates) {
                    if (day.getText().trim().equals(date)) {
                        day.click();
                        notFound = false;
                        break;
                    }
                }

            } else {

                // Decide Next or Prev dynamically using month index + year compare
                int displayedMonthIndex = getMonthIndex(displayedMonth);
                int targetMonthIndex = getMonthIndex(month);

                int displayedYearInt = Integer.parseInt(displayedYear);
                int targetYearInt = Integer.parseInt(year);

                if (displayedYearInt < targetYearInt ||
                        (displayedYearInt == targetYearInt && displayedMonthIndex < targetMonthIndex)) {

                    // go forward
                    driver.findElement(By.xpath("//a[@title='Next']")).click();

                } else {
                    // go backward
                    driver.findElement(By.xpath("//a[@title='Prev']")).click();
                }

                wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("ui-datepicker-div")));
            }
        }
    }

    // Helper: month name -> index (0-11)
    public static int getMonthIndex(String month) {
        String[] months = {"January", "February", "March", "April", "May", "June",
                "July", "August", "September", "October", "November", "December"};

        for (int i = 0; i < months.length; i++) {
            if (months[i].equalsIgnoreCase(month)) {
                return i;
            }
        }
        return -1; // if month not found
    }

    public static void main(String[] args) {

        WebDriver driver = new ChromeDriver();
        driver.get("https://syntaxprojects.com/jquery-date-picker-demo-homework.php");
        driver.manage().window().maximize();

        dateSelection(driver, By.xpath("//input[@id='from_date']"), "June", "2026", "23");
        dateSelection(driver, By.xpath("//input[@id='to_date']"), "July", "2027", "23");
        driver.close();
    }
}
