package basicAutomation;
import java.util.List;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class FindElements 
{

	public static void main(String[] args) 
	{
	 WebDriver driver=new ChromeDriver();
	 driver.get("https://www.saucedemo.com/");
	 //locators
	 driver.findElement(By.id("user-name")).sendKeys("standard_user");
	 driver.findElement(By.id("password")).sendKeys("secret_sauce");
	 driver.findElement(By.id("login-button")).click();
	 
	 // get product detail
	 List<WebElement> pdt_details = driver.findElements(By.className("inventory_item_name"));
	 for(WebElement pdt:pdt_details)
	 {
	 String pdt_name=pdt.getText();
     System.out.println("Product name: "+pdt_name);
     }
 driver.quit();
 
}
}