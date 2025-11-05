package basicAutomation;

import java.util.ArrayList;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

//import io.github.bonigarcia.wdm.WebDriverManager;

public class HacketEarth {

	public List<String> runTest() {
		
	//	WebDriverManager.chromedriver().setup();
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		
		 // Create list to add Strings
        List<String> results = new ArrayList<>();

        //1. Navigate to home page . Find the header 
        driver.get("https://projects.hackerearth.com/p2/index.html#/");
        WebElement header = driver.findElement(By.tagName("h1")); 
        results.add(header.getText());
        
        //2. navigate to blog page and get the title of that page
        driver.navigate().to("https://projects.hackerearth.com/p2/index.html#/blog");
        results.add(driver.getTitle());
        
        //3. From the blog page. Click on Latest Blog link and get the description
         driver.findElement(By.xpath("//a[normalize-space()='Latest Posts']")).click(); 
  
        WebElement textdetails=driver.findElement(By.xpath("//p[@class='sc-buNqiq iNuMMX']"));
        String postdesc=textdetails.getText();
        System.out.println("The deatils are"+postdesc);
        results.add(postdesc);

        //Close all the tabs
        driver.quit();
        
        return results;
        
   
        
	} 
	 public static void main(String[] args) {
		 
		     HacketEarth obj=new HacketEarth();
	        List<String> testResults = obj.runTest();
	        System.out.println("Test Results: " + testResults);
	    }
}

