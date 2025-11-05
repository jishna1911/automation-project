package basicAutomation;
import java.util.Set;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WindowType;
import org.openqa.selenium.chrome.ChromeDriver;
public class WindowHandling
   {

	public static void main(String[] args)
	{
		
			  	// Initialize the Chrome browser
				WebDriver driver=new ChromeDriver();
			
				// Maximize the browser window
				driver.manage().window().maximize();
		     
				// Open the main tab and navigate to Google https://www.google.com
				driver.get("https://www.google.com");
				// Store the handle (ID) of the main window
				String mainWindowHandle=driver.getWindowHandle();
		     
				// switch to  a new tab and navigate to YouTube  https://www.youtube.com
				driver.switchTo().newWindow(WindowType.TAB);
				driver.get("https://www.youtube.com");
				
				// Open another new tab and navigate to Gmail https://www.gmail.com
				driver.switchTo().newWindow(WindowType.TAB);
				driver.get("https://www.gmail.com");
				
		       // Display window details---- Create a set
				 Set<String> windowhandles =driver.getWindowHandles();
		      
				// Loop through all open window handles (tabs)
		          for(String handle:windowhandles)
		          {	  
		       	   // Switch to the current window/tab
		       	   driver.switchTo().window(handle);
					
					   // Print the window handle ID
		       	   System.out.println("The window handle ID is : "+handle);
					 
					  // Get and print the title of the current page
		       	   String pageTitle=driver.getTitle();
					   System.out.println("The title is : "+pageTitle);
					
			          // Close the YouTube tab only
					   if(pageTitle.contains("YouTube"))
						 {
						     System.out.println("Closing you Tube Tab");
						     driver.close();
					     }
					 
		          }	 
		          
				// Switch focus back to the main window
		          driver.switchTo().window(mainWindowHandle);
		          System.out.println("Switching back to main window");
					
				// Print the title of the main window to confirm
		          System.out.println("The title is : "+driver.getTitle());
				
				// Close all windows
			     driver.quit();
		    
			}    
		}

