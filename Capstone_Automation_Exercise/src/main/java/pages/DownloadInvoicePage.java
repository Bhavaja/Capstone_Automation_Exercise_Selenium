package pages;


import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class DownloadInvoicePage extends BasePage{
	
	
	// **************** Locators **************** //
	By downloadInvoiceButton = By.xpath("//a[text()='Download Invoice']");

    public DownloadInvoicePage(WebDriver driver) {
    	super(driver);  
    }
    // **************** Actions **************** //
    public void openUrl(String url) {
        driver.get(url);
    }
    
    public void clickDownloadInvoice() {
    	driver.findElement(downloadInvoiceButton).click();
    }

    

}
