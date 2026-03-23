package base;

import java.util.Properties;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.testng.Assert;


  public class Action extends BaseClass {
	  
	  WebDriver driver;
	   Properties prop;

	    public Action(WebDriver driver, Properties prop) {
	        this.driver = driver;
	        this.prop = prop;
	    }

	
	  public void jsClick(String locatorKey) {
			WebElement element = getElement(locatorKey);
			((JavascriptExecutor) driver).executeScript("arguments[0].click();", element);
			
		}
	  

	   public void verifyTitle(String title) {
		   Assert.assertEquals(driver.getTitle(), title);
	   }
	    
	    
	    
	    public By getLocator(String locatorKey) {
			By by = null;

			if (locatorKey.endsWith("_id"))
				by = By.id(prop.getProperty(locatorKey));
			else if (locatorKey.endsWith("_className"))
				by = By.className(prop.getProperty(locatorKey));

			else if (locatorKey.endsWith("_linkText"))
				by = By.linkText(prop.getProperty(locatorKey));

			else if (locatorKey.endsWith("_partialLinkText"))
				by = By.partialLinkText(prop.getProperty(locatorKey));

			else if (locatorKey.endsWith("_xpath"))
				by = By.xpath(prop.getProperty(locatorKey));
			else if (locatorKey.endsWith("_css"))
				by = By.cssSelector(prop.getProperty(locatorKey));
			else if (locatorKey.endsWith("_name"))
				by = By.name(prop.getProperty(locatorKey));
			else if (locatorKey.endsWith("_tagName"))
				by = By.tagName(prop.getProperty(locatorKey));
			return by;
		}
	    
	    
	    public WebElement getElement(String locatorKey) {
	        return driver.findElement(getLocator(locatorKey));
	    }
	    
	    
	    public void type(String locatorKey, String value) {
	        WebElement element = getElement(locatorKey);
	        element.clear();
	        element.sendKeys(value);
	    }

	    public void click(String locatorKey) {
	        getElement(locatorKey).click();
	    }
	    
	    
		
		  public boolean validateDashboard(String locatorKey) {
		  
			  try {
			        WebElement dashboard = getElement(locatorKey);
			        return dashboard.isDisplayed();
			    } catch (Exception e) {
			        return false;
			    }
		  }


}
