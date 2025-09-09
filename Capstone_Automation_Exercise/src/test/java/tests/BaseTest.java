package tests;

import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

import utils.DriverFactory;

public class BaseTest {
	
	@BeforeMethod
    public void setUp() {
        // Browser can later come from config.properties
        DriverFactory.initDriver("chrome");
        DriverFactory.getDriver().get("https://automationexercise.com/");
    }

    @AfterMethod
    public void tearDown() {
        DriverFactory.quitDriver();
    }

}
