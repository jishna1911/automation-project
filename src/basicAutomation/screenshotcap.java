package basicAutomation;

import org.openqa.selenium.chrome.ChromeDriver;

import java.io.File;
import java.io.IOException;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
public class screenshotcap {

	public static void main(String[] args) throws IOException
	{
     WebDriver driver = new ChromeDriver();
     driver.get("https://www.saucedemo.com/");
     driver.manage().window().maximize();
     File src =((TakesScreenshot)driver).getScreenshotAs(OutputType.FILE);
     File dest = new File("C:\\screenshotEclipse\\webpage.png");
     FileUtils.copyFile(src, dest);
     System.out.println("Files copied to destination");
     driver.findElement(By.id("user-name")).sendKeys("standard_user");
     driver.findElement(By.id("password")).sendKeys("secret_sauce");
     WebElement submitbtn = driver.findElement(By.id("login-button"));
     File btnsrc = submitbtn.getScreenshotAs(OutputType.FILE);
     File btndest = new File("C:\\screenshotEclipse\\button.png");
     FileUtils.copyFile(btnsrc, btndest);
     System.out.println("Web Element copied to destination");
     driver.quit();
    
	}

}
