package TestRunner;
 
import org.junit.runner.RunWith;
 
import io.cucumber.junit.Cucumber;

import io.cucumber.testng.AbstractTestNGCucumberTests;

import io.cucumber.testng.CucumberOptions;
 
@RunWith(Cucumber.class)

@CucumberOptions(features="src\\test\\resource\\features\\Tasks.feature",

glue="StepDefination",
plugin = {"pretty"  ,
        "html:target/Cucumber/log.html",      //html file
        "junit:target/Junit/log.xml",         //junit file
        "json:target/Json/log.json",          //json file
        "com.aventstack.extentreports.cucumber.adapter.ExtentCucumberAdapter:"})

public class TestRunner extends AbstractTestNGCucumberTests{
 
}






