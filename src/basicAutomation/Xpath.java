package basicAutomation;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Xpath 
{

	public static void main(String[] args) 
	{
		
		WebDriver driver=new ChromeDriver();
	    driver.get("https://www.saucedemo.com/");
	    driver.findElement(By.className("input_error")).sendKeys("standard_user");
	    driver.findElement(By.id("password")).sendKeys("secret_sauce");
	    driver.findElement(By.className("submit-button")).click(); 
        WebElement text=driver.findElement(By.xpath("//div[text()='Swag labs']"));
        String logotext=text.getText();
        System.out.println(logotext);
        
        


	}

}
