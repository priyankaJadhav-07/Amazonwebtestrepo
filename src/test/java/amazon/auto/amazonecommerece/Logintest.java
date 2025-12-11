package amazon.auto.amazonecommerece;

import org.testng.annotations.Test;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

import amazon.pages.LoginPage;
import amazon.utils.BrowserDriver;
import io.github.bonigarcia.wdm.WebDriverManager;

public class Logintest {
		    
		    @Test
		    public void loginToAmazon() {

	            WebDriver driver = BrowserDriver.getDriver();
		    	
		        LoginPage loginpage = new LoginPage(driver);
		        
		        loginpage.goTo();
		        		        
		        loginpage.enterEmailorPhone("test@gm.com");
		        loginpage.clickContinue();
		        loginpage.enterPassword("Tulkit");
		        loginpage.signin();

	}	    
		    

}
