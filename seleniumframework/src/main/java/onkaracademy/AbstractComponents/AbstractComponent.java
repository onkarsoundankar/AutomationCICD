package onkaracademy.AbstractComponents;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.ElementClickInterceptedException;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import onkaracademy.pageobjects.CartPage;
import onkaracademy.pageobjects.OrderPage;

public class AbstractComponent {

	WebDriver driver;
	
	public AbstractComponent(WebDriver driver) {
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}
	
	@FindBy(xpath="//button[@routerlink='/dashboard/cart']")
	WebElement cartheader;
	
	@FindBy(xpath="//button[@routerlink='/dashboard/myorders']")
	WebElement orderheader;
	
	protected By spinner = By.cssSelector(".ngx-spinner-overlay");


	public void WaitForElementToAppear(By findby)
	{  
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		
		wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(findby));
	}
	
	
	public void WaitForWebElement(WebElement element)
	{  
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		
		wait.until(ExpectedConditions.visibilityOf(element));
	}

	
	public void WaitForElementToDisappear(By spinner)
	{
	    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
	    wait.until(driver ->
        driver.findElements(spinner).size() == 0);
	}
	
	
	public void waitForSpinnerToDisappear(By spinner)
	{
	    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));
	    wait.until(ExpectedConditions.or(
	        ExpectedConditions.invisibilityOfElementLocated(spinner),
	        ExpectedConditions.numberOfElementsToBe(spinner, 0)
	    ));
	}

	
	public void scrollToElement(WebElement element)
	{
	    JavascriptExecutor js = (JavascriptExecutor) driver;
	    js.executeScript("arguments[0].scrollIntoView({block:'center'});", element);
	}

	public void waitForElementToBeClickable(WebElement element)
	{
	    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));
	    wait.until(ExpectedConditions.refreshed(
	            ExpectedConditions.elementToBeClickable(element)
	    ));
	}


	
	public CartPage gotoCart()
	{
		  cartheader.click();
		  CartPage cartpage = new CartPage(driver);
		  return cartpage;
	}
	
	
	public OrderPage gotoOrders()
	{
		  orderheader.click();
		  OrderPage orderpage = new OrderPage(driver);
		  return orderpage;
	}
	
	
}
