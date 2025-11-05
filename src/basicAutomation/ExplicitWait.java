package basicAutomation;
import java.time.Duration;
import java.util.ArrayList;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class ExplicitWait {
	
	//Task1 - Get Title and page Header
	
	// 1.Open the url: https://projects.hackerearth.com/p5/index.html#/
	// 2.wait for the page title using ExpectedConditions.titleContains()
	// 3.Retrieve the page title 
	// 4.wait for the header element to be present using ExpectedConditions.PresenceOfElementLocated
	// 5.Extract the header of the text using getText()
	// 6.Return both elements as List<Object>
	
	public List<Object> titleHeader(WebDriver driver)
	{
		//1. Open the url: https://projects.hackerearth.com/p5/index.html#/
		 driver.get("https://projects.hackerearth.com/p5/index.html#/");
		 
		//2 wait for the page title using ExpectedConditions.titleContains()
		 WebDriverWait wait=new  WebDriverWait(driver,Duration.ofSeconds(10));
		 wait.until(ExpectedConditions.titleContains(driver.getTitle()));

		 //Charts and Data Playground
	
		// 3.Retrieve the page title 
		 String pageTitle= driver.getTitle();
		 
		// wait for the header element to be present using ExpectedConditions.PresenceOfElementLocated
		 WebElement pageHeader=wait.until(ExpectedConditions.presenceOfElementLocated(By.tagName("h1")));
		 
		//Extract the header of the text using getText()
		 String header=pageHeader.getText();
		 
		//Return both elements as List<Object>
		 List<Object> details=new ArrayList<>();
		 
		 details.add(pageTitle);
		 details.add(header);
		 
	     return details;
	}
	
	public static void main(String[] args) {
		WebDriver driver= new ChromeDriver();
		ExplicitWait obj=new ExplicitWait();
		System.out.println("values inside list: "+obj.titleHeader(driver));
		driver.quit();

	}

}



