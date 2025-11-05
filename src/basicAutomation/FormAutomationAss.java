package basicAutomation;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class FormAutomationAss 
{

	public static void main(String[] args)
	{
		WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://www.tutorialspoint.com/selenium/practice/selenium_automation_practice.php");
        
         WebElement name = driver.findElement(By.id("name"));
         name.sendKeys("Jishna");
         
         WebElement email = driver.findElement(By.id("email"));
         email.sendKeys("jishna@gmail.com");
         
         WebElement gender = driver.findElement(By.xpath("//*[@id=\"practiceForm\"]/div[3]/div/div/div[2]/input"));
         gender.click();
        
       /*  WebElement genderFemale = driver.findElement(By.xpath("//label[text()='Female']"));
         genderFemale.click();
        */ 
         WebElement phone = driver.findElement(By.name("mobile"));
         phone.sendKeys("0123456789");
         
         WebElement dateField = driver.findElement(By.id("dob"));
         dateField.sendKeys("09/25/2025");
         
         WebElement subject = driver.findElement(By.id("subjects"));
         subject.sendKeys("Computer");
         
  /*       WebElement checkbox = driver.findElement(By.xpath("//input[@type='checkbox']"));
         checkbox.click();
   */      
         WebElement checkbox = driver.findElement(By.xpath("//*[@id=\"practiceForm\"]/div[7]/div/div/div[2]/input"));
         checkbox.click();
         
         WebElement upload = driver.findElement(By.id("picture"));
         upload.sendKeys("C:\\Users\\jishn\\OneDrive\\Pictures\\Screenshots\\Screenshot (1).png"); 


         WebElement address = driver.findElement(By.xpath("//textarea[@id='picture']"));
         address.sendKeys("xvvnnmh");
         
         WebElement statedropdown = driver.findElement(By.id("state"));
         Select sdropdown = new Select(statedropdown);
         sdropdown.selectByVisibleText("NCR");
         
         WebElement citydropdown = driver.findElement(By.id("city"));
         Select cdropdown = new Select(citydropdown);
         cdropdown.selectByIndex(1);
         
         
         WebElement login = driver.findElement(By.xpath("//input[@type='submit']"));
         login.click();
         
         System.out.println("Form submitted");
         
        // driver.quit();
         
	}

}
