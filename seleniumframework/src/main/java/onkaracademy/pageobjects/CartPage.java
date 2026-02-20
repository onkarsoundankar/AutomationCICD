package onkaracademy.pageobjects;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import onkaracademy.AbstractComponents.AbstractComponent;

public class CartPage extends AbstractComponent {
	
	
	WebDriver driver;
	
	public CartPage(WebDriver driver)
	{
		super(driver);
		this.driver=driver;
		PageFactory.initElements(driver, this);
		
	}
	
	@FindBy(css=".cartSection h3")
	List<WebElement> cartproducts;
	
	
	@FindBy(xpath="//button[normalize-space()='Checkout']")
	WebElement checkout;
	
	
	public Boolean VerifyProductDisplayName(String ProductName)
	{
		Boolean match = cartproducts.stream().anyMatch(cartproduct->cartproduct.getText().equalsIgnoreCase(ProductName));
		return match; 
	}
	
	public CheckoutPage gotocheckout()
	{
		WaitForWebElement(checkout);
		checkout.click();
		return new CheckoutPage(driver);
	}

}
