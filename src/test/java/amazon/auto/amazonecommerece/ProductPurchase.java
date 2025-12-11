package amazon.auto.amazonecommerece;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

import amazon.pages.CartPage;
import amazon.pages.CheckoutPage;
import amazon.pages.HomePage;
import amazon.pages.ProductDetailsPage;
import amazon.utils.BrowserDriver;
import io.github.bonigarcia.wdm.WebDriverManager;

public class ProductPurchase {

	@Test
	public void searchProduct() {
		
			
              WebDriver driver = BrowserDriver.getDriver();
              
              HomePage homepagenav=new HomePage(driver);
              homepagenav.clickonLogo();
              homepagenav.accountAndList();
              
              homepagenav.enterSearchText("Philips Avent Natural Plastic Baby Feeding Bottle | No.1 Brand Recommended by Moms Worldwide");
              homepagenav.selectProductfromList();
              
               //Switch to new Amazon tab
              String parent = driver.getWindowHandle();
              for (String win : driver.getWindowHandles()) {
                  if (!win.equals(parent)) {
                      driver.switchTo().window(win);
                      break;
                  }
              }
             
              ProductDetailsPage productpage=new ProductDetailsPage(driver);
              productpage.AddElementtoCart();
              
              CartPage cart=new CartPage(driver);
              cart.opencart();
              
              CheckoutPage checkout=new CheckoutPage(driver);
              checkout.checkOutProd();
              checkout.clickContinuebutton();
              checkout.cashOnDelivery();              
              

	}

}
