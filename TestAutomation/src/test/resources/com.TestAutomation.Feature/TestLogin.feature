Feature: Login Functionality
Scenario: Successful Login with valid credentials
Given user opens the browser
And user navigates to the Webpage
And user logs in using credentials from Excel
|LoginData.xlsx|
And user clicks the Submit button
Then user verify the new page url 
And user verify the Success Message from Excel
|LoginData.xlsx|
And user verify the Logout button
And User closes the Browser
