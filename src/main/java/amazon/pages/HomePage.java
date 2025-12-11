package amazon.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

import amazon.basepage.BasePage;

public class HomePage extends BasePage {

	public HomePage(WebDriver driver) {
		super(driver);
	}

	@FindBy(id = "twotabsearchtextbox")
    private WebElement searchBox;

    
    @FindBy(id = "nav-search-submit-button")
    private WebElement searchButton;
   
    @FindBy(id = "nav-link-accountList")
    private WebElement accountAndLists;
   
    @FindBy(id = "nav-logo-sprites")
    private WebElement amazonLogo;
    
    @FindBy(xpath="//div[@data-asin='B09R165TZX']")
    private WebElement bottleproduct;
    
    By productload =By.xpath("//div[@data-asin='B09R165TZX']");

    public void accountAndList() {
    	accountAndLists.click();
    }
    
    public void clickonLogo() {
    	amazonLogo.click();
    }
    
    public void enterSearchText(String text) {
        searchBox.clear();
        searchBox.sendKeys(text);
    }

    public void selectProductfromList() {
    	searchButton.click();
    	waitForElementToappear(productload); // Wait for products to load
        scrollToElement(bottleproduct); // Scroll to product
        bottleproduct.click(); // Click the product
   }

}
