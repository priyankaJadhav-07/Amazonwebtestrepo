package amazon.basepage;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class BasePage {
		
		protected WebDriver driver;
		
		public BasePage(WebDriver driver) {
			this.driver=driver;
			PageFactory.initElements(driver, this); 
		
		driver.manage().window().maximize();        
		
		//driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		}
		
		public void navigateTo(String url)
		{
			driver.get(url);
		}
		
		public void waitForElementToappear(By locator) {
			 WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
			    wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
		}
		public void waitForElementTodisappear(By locator) {
		    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		    wait.until(ExpectedConditions.invisibilityOfElementLocated(locator));
		}
		
		public void scrollToElement(WebElement locator) {
		    JavascriptExecutor js = (JavascriptExecutor) driver;
		    js.executeScript("arguments[0].scrollIntoView(true);", locator);
		}
		
		public void scrollToElementCenter(WebElement element) {
		    JavascriptExecutor js = (JavascriptExecutor) driver;
		    js.executeScript("arguments[0].scrollIntoView({behavior:'auto', block:'center'});", element);
		}
		
		/*public void setText(WebElement element, String value) {
		    waitForElementToappear(By.id(element.getAttribute("id")));
		    element.clear();
		    element.sendKeys(value);
		}*/
		
		/*public void setTextToInput(String value, WebElement field )
		{
		  field.sendKeys(value);
		}*/
		
		public void clickOnElement(WebElement button)
		{
			button.click();
		}
		
		public void tearDown()
		{
			if(driver!=null)
			{
				driver.quit();
			}

	    }

}
