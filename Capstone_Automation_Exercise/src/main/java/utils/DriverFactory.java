package utils;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

public class DriverFactory {
	
	 private static ThreadLocal<WebDriver> driver = new ThreadLocal<>();

	    // Initialize browser
	    public static WebDriver initDriver(String browser) {
	        if (browser.equalsIgnoreCase("chrome")) {
	            driver.set(new ChromeDriver());
	        } else if (browser.equalsIgnoreCase("firefox")) {
	            driver.set(new FirefoxDriver());
	        } else if (browser.equalsIgnoreCase("edge")) {
	            driver.set(new EdgeDriver());
	        } else {
	            throw new IllegalArgumentException("Browser not supported: " + browser);
	        }

	        // Common settings
	        getDriver().manage().window().maximize();
	        getDriver().manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

	        return getDriver();
	    }

	    // Get driver instance
	    public static WebDriver getDriver() {
	        return driver.get();
	    }

	    // Quit driver
	    public static void quitDriver() {
	        if (getDriver() != null) {
	            getDriver().quit();
	            driver.remove();
	        }
	    }

}
