package com.TestAutomation.Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;


public class LoggedInPage{
	WebDriver driver;
	static By succcessText=By.xpath("//p//strong");
	static By logoutButton=By.xpath("//a[text()='Log out']");
	
	public LoggedInPage(WebDriver driver)
	{
		this.driver=driver;
	}
	
	public boolean isUrlCorrect()
	{
		return driver.getCurrentUrl().contains("logged-in-successfully");
	}
	
	public String getSuccessMessage()
	{
		return driver.findElement(succcessText).getText();
	}
	
	public boolean isLogoutDisplayed()
	{
		return driver.findElement(logoutButton).isDisplayed();
	}

}
