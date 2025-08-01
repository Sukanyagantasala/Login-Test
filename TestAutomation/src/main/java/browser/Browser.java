package browser;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;

public class Browser {
	
	
	public static WebDriver driver;
	//	Open the browser based on the choice
	
	public static void openBrowser()throws Exception
	{
		
		try
		{
			String choice=Utility.properties("browser");
			if (choice.equalsIgnoreCase("Chrome"))
            	driver = new ChromeDriver();
			else if (choice.equalsIgnoreCase("Edge"))
            	driver = new EdgeDriver();


		}
		catch(Exception e)
		{
			System.out.println("Exception in openBrowser Method" +e);
		}
	}
	
//	Method for Navigating To URL
	public static void navigateToUrl(String str) throws Exception {
		try
		{
			driver.get(Utility.properties("url"));
			driver.manage().window().maximize();
			
		}
		catch(Exception e)
		{
			System.out.println("Exception in navigateToUrl method" +e);
		}
	}
	
// Method for Closing the Browser
	public static void closeBrowser() throws Exception{
		try
		{
			driver.quit();
		}
		catch(Exception e)
		{
			System.out.println("Exception in closeBrowser method" +e);
		}
	}

}
