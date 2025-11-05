package basicAutomation;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class PreparatoryDemo {
	
	public String ChartValidation(WebDriver driver)
	{
		//Open the url: https://projects.hackerearth.com/p5/index.html#/
		driver.get("https://projects.hackerearth.com/p5/index.html#/");
		
		// Locate "Bar Chart" and click using JavaScriptExecutor
		WebElement barchart=driver.findElement(By.xpath("//h3[normalize-space()='Bar Chart']"));
		JavascriptExecutor js= (JavascriptExecutor)driver;
		js.executeScript("arguments[0].scrollIntoView(true)",barchart);
		js.executeScript("arguments[0].click();",barchart);
		
		//Wait for Add button to be clickable using ElementToBeClickable
		WebDriverWait wait=new WebDriverWait(driver,Duration.ofSeconds(15));
		wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//button[normalize-space()='Add Data']")));
		
		// driver.findElement(By.xpath("//input[@id='user-name']"))	;	
		
		//Click the Add button using JavaScriptExecutor without providing input values
		WebElement AddData=driver.findElement(By.xpath("//button[normalize-space()='Add Data']"));
		js.executeScript("arguments[0].click();",AddData);
		
		//Wait for the error message element to be present using ExpectedConditions.presenceOfElementLocated
		wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//p[normalize-space()='All fields are required!']")));
		
		//Return the error message text using getText() 
		WebElement errorText=driver.findElement(By.xpath("//p[normalize-space()='All fields are required!']"));
		
		String erromessage=errorText.getText();
		
		return erromessage;
		
	}
	
	public static void main(String[] args) {
		WebDriver driver= new ChromeDriver();
		PreparatoryDemo obj=new PreparatoryDemo();
		System.out.println("The error message is : "+obj.ChartValidation(driver));
		driver.quit();
	}

}




