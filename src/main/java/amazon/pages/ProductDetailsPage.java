package amazon.pages;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

import amazon.basepage.BasePage;

public class ProductDetailsPage extends BasePage {

	public ProductDetailsPage(WebDriver driver) {
		super(driver);
	}	
	
	@FindBy (xpath="//input[@id='add-to-cart-button']") 
    private WebElement addtocartbutton;
	
	public void AddElementtoCart() {
        scrollToElement(addtocartbutton); // Scroll to product
		addtocartbutton.click(); //click on button
    }
	}
