package basicAutomation;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import java.util.List;

public class AssignmentFormAutomation
{
    public static void main(String[] args) 
    		//throws InterruptedException 
    {
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://www.tutorialspoint.com/selenium/practice/selenium_automation_practice.php");

        WebElement firstName = driver.findElement(By.id("name"));
        firstName.sendKeys("Jishna");

        WebElement email = driver.findElement(By.name("email"));
        email.sendKeys("jishna@gmail.com");

        WebElement genderFemale = driver.findElement(By.xpath("//input[@id='gender']"));
        genderFemale.click();
       
        
   //    WebElement genderFemale = driver.findElement(By.xpath("//label[text()='Female']"));
    //    genderFemale.click();
        
      //  driver.findElement(By.xpath("//label[text()='Female']")).click();

  /*      WebElement btn=driver.findElement(By.xpath("//label[text()='Female']"));
        JavascriptExecutor js= (JavascriptExecutor)driver;
        js.executeScript("arguments[0].click();",btn);
*/
         
        WebElement phone = driver.findElement(By.id("mobile"));
        phone.sendKeys("1234567890");
        
        WebElement dateField = driver.findElement(By.id("dob"));
        dateField.sendKeys("09/25/2025");
           
        WebElement subjects = driver.findElement(By.id("subjects"));
        subjects.sendKeys("Computer");
        
        WebElement agreeCheckbox = driver.findElement(By.xpath("//input[@type='checkbox']"));
        agreeCheckbox.click();

     /*   WebElement fileInput = driver.findElement(By.xpath("//input[@id='picture']"));
        String imageFilePath = "C:\\screenshotEclipse\\webpage.png\\"; 
        fileInput.sendKeys(imageFilePath);
     */
        
  
        WebElement uploadElement = driver.findElement(By.xpath("//input[@id='picture']"));
        uploadElement.sendKeys("C:\\screenshotEclipse\\webpage.png\\"); 
        WebElement uploadButton = driver.findElement(By.id("picture")); 
        uploadButton.click();
     
        WebElement address = driver.findElement(By.xpath("//textarea[@id='picture']"));
        address.sendKeys("Krishna");
        
 /*       WebElement address=driver.findElement(By.xpath("//textarea[@id='picture']"));
        JavascriptExecutor js1= (JavascriptExecutor)driver;
        js.executeScript("arguments[0].value='krishna';",address); 
*/
        
       
       WebElement statedropdown = driver.findElement(By.id("state"));
       Select sdropdown = new Select(statedropdown);
       sdropdown.selectByVisibleText("NCR");
       
       WebElement citydropdown = driver.findElement(By.id("city"));
       Select cdropdown = new Select(citydropdown);
       cdropdown.selectByIndex(1);
       
       
       WebElement login = driver.findElement(By.xpath("//input[@type='submit']"));
       login.click();
    
        		
      
        System.out.println("Form submitted successfully!");

       
     //   driver.quit();
    }
} 







