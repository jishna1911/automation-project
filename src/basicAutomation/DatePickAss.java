package basicAutomation;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class DatePickAss
{
    public static void main(String[] args) 
    {
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        
        // Open practice datepicker
        driver.get("https://jqueryui.com/datepicker/");
        
        // Switch to frame (this site uses an iframe)
        driver.switchTo().frame(0);

        // Locate date field
        WebElement dateField = driver.findElement(By.id("datepicker"));

        // Clear and enter date in required format (MM/DD/YYYY here)
        dateField.clear();
        dateField.sendKeys("09/25/2025");

        System.out.println("Date entered successfully!");

        driver.quit();
    }
} 








