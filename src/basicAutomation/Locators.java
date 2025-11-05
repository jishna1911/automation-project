package basicAutomation;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Locators 
{

	public static void main(String[] args) 
	{
	/*    WebDriver driver=new ChromeDriver();
	    driver.get("https://www.saucedemo.com/");
	    driver.findElement(By.name("user-name")).sendKeys("standard_user");
	    driver.findElement(By.name("password")).sendKeys("secret_sauce");
	    driver.findElement(By.name("login-button")).click();
	 //   driver.quit();

	/*	WebDriver driver=new ChromeDriver();
	    driver.get("https://www.saucedemo.com/");
	    driver.findElement(By.id("user-name")).sendKeys("standard_user");
	    driver.findElement(By.id("password")).sendKeys("secret_sauce");
	    driver.findElement(By.id("login-button")).click();
	    driver.quit();*/
		
		WebDriver driver=new ChromeDriver();
	    driver.get("https://www.saucedemo.com/");
	   driver.findElement(By.className("input_error")).sendKeys("standard_user");
	    driver.findElement(By.id("password")).sendKeys("secret_sauce");
	    driver.findElement(By.className("submit-button")).click(); 
	    
	  WebElement products = driver.findElement(By.tagName("span"));
	 System.out.println("Header Text is : "+products.getText());
	driver.findElement(By.linkText("LinkedIn")).click();
	driver.findElement(By.partialLinkText("r")).click();
	
	 
	 driver.quit();
		
	}

}
