package com.TestAutomation.StepDefinition;

import org.testng.Assert;

import com.TestAutomation.Pages.LoggedInPage;
import com.TestAutomation.Pages.LoginPage;
import com.TestAutomation.excel.Excel;

import browser.Browser;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;

public class LoginTest {
	LoginPage loginPage;
	LoggedInPage loggedInPage;
	String username, password,expectedText;
	
	
	@Given("user opens the browser")
	public void user_opens_the_browser() throws Exception {
		Browser.openBrowser();
	}

	@And("user navigates to the Webpage")
	public void user_navigates_to_the_webpage() throws Exception {
	   
	   loginPage=new LoginPage(Browser.driver);
	   Browser.navigateToUrl("url");
	    
	}

	@And("user logs in using credentials from Excel")
	public void user_logs_in_using_credentials_from_excel(io.cucumber.datatable.DataTable dataTable) {
	    username=Excel.getCellData(0, 0);
	    password=Excel.getCellData(0, 1);
	    loginPage.enterUsername(username);
	    loginPage.enterPassword(password);
	    
	}

	@And("user clicks the Submit button")
	public void user_clicks_the_submit_button() {
	    loginPage.clickSubmit();
	}

	@Then("user verify the new page url")
	public void user_verify_the_new_page_url() {
		loggedInPage=new LoggedInPage(Browser.driver);
	    Assert.assertTrue(loggedInPage.isUrlCorrect());
	}

	@And("user verify the Success Message from Excel")
	public void user_verify_the_success_message_from_excel(io.cucumber.datatable.DataTable dataTable) {
	    expectedText=Excel.getCellData(0, 2);
	    String actualText=loggedInPage.getSuccessMessage();
	    Assert.assertTrue(actualText.contains(expectedText));
	}

	@And("user verify the Logout button")
	public void user_verify_the_logout_button() {
	    Assert.assertTrue(loggedInPage.isLogoutDisplayed());
	}
	
	@And("User closes the Browser")
	public void user_closes_the_browser() throws Exception {
	    Browser.closeBrowser();
	}




}
