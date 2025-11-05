package basicAutomation;
import java.util.List;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;
public class DropDown
{
	public static void main(String[] args) {
	
		//Create WebDriver Instance
		WebDriver driver=new ChromeDriver();
		//Maximize window
		driver.manage().window().maximize();
		//Launch URL
		driver.get("https://letcode.in/dropdowns");
		
			//--------------Single Select Drop down----------------
		
		//Locate DropDown
		WebElement fruits=driver.findElement(By.id("fruits"));
		
		//Create an instance of Select class
		Select fruitsdropDown=new Select(fruits);
		
		//1.Select an item using Index
		fruitsdropDown.selectByIndex(4);
		System.out.println("The selected value is :"+fruitsdropDown.getFirstSelectedOption().getText());
		
		//2.select an item using Value
		fruitsdropDown.selectByValue("0");
		System.out.println("The selected value is :"+fruitsdropDown.getFirstSelectedOption().getText());
		
		//3.Select an item using Visible Text
		fruitsdropDown.selectByVisibleText("Orange");
		System.out.println("The selected value is :"+fruitsdropDown.getFirstSelectedOption().getText());
		
		//4. Display all items in the drop down
		List<WebElement>items=fruitsdropDown.getOptions();
		System.out.println("The items in the list are ");
		for(WebElement item:items)
		{
			System.out.println(item.getText());
		}
		
		//5. Find the size of list
		int listsize=items.size();
		System.out.println("The size of the list is: "+listsize);
		
		
		//----------------Multi select drop down--------------
		
		//Locate the multi select drop down
		WebElement superheros=driver.findElement(By.id("superheros"));
		//create an instance of select class
		Select herosdropdown=new Select(superheros);
		// check whether the drop down is multiselect or not
		if(herosdropdown.isMultiple())
		{
			System.out.println("Multiselect possible");
		     //Select multiple items
			
		     //1. Select by value   
			herosdropdown.selectByValue("ds");
			
		     //2. select by Index
			herosdropdown.selectByIndex(0);
			
		     //3. select by Visible text
			herosdropdown.selectByVisibleText("Captain America");
			
		     //4. Display all selected items
			
			List<WebElement>selectedheros=herosdropdown.getAllSelectedOptions();
			System.out.println("The selected items are :");
			for(WebElement heros:selectedheros)
			{
				System.out.println(heros.getText());
			}
			
		
		//Nb: After selecting an item, deselect it
			//herosdropdown.deselectByValue("ds");
			//herosdropdown.deselectByIndex(0);
			//herosdropdown.deselectByVisibleText("Captain America");
			
			// for deselecting all selected items
			//herosdropdown.deselectAll();
		}
		else
		{
			System.out.println("This drop down doesn't allow multiple elements to be selected");
		}
		driver.quit();
	}
}

