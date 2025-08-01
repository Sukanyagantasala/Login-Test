package com.TestAutomation.TestRunner;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

@CucumberOptions(features = "src\\test\\resources\\com.TestAutomation.Feature\\TestLogin.feature",
glue = {"com.TestAutomation.StepDefinition"},
plugin= {"pretty","html:target/CucumberTestNgReport/LoginTest_report.html"})



public class TestRunner extends AbstractTestNGCucumberTests{

}
