package com.TestAutomation.Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;


public class LoginPage{
	WebDriver driver;
	static By username=By.id("username");
	static By password=By.id("password");
	static By submit=By.className("btn");
	
	
	
	public LoginPage(WebDriver driver) {
		this.driver=driver;
	}

	public void enterUsername(String user)
	{
		driver.findElement(username).sendKeys(user);
	}
	
	public void enterPassword(String pass)
	{
		driver.findElement(password).sendKeys(pass);
	}
	
	public void clickSubmit()
	{
		driver.findElement(submit).click();
	}

}
