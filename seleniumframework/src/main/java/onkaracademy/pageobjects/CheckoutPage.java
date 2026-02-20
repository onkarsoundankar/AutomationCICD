package onkaracademy.pageobjects;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.ElementClickInterceptedException;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import onkaracademy.AbstractComponents.AbstractComponent;

public class CheckoutPage extends AbstractComponent {
	
	
	
WebDriver driver;

public CheckoutPage(WebDriver driver)
{
	super(driver);
	this.driver=driver;
	PageFactory.initElements(driver, this);
}
	
	
@FindBy(xpath="//input[@placeholder='Select Country']")
WebElement textbox;

@FindBy(xpath="//section[@class='ta-results list-group ng-star-inserted']//span")
List<WebElement> countrieslist;

@FindBy(css=".action__submit")
WebElement placeorderbutton;



public void selectcountry()
{
	textbox.sendKeys("Ind");
	for(WebElement country:countrieslist)
    {
    	if(country.getText().equalsIgnoreCase("India"))
    	{
    	country.click();
    	break;
    	}
    }
    
}

public ConfirmationPage placeorder()
{
    // Wait for all known loaders
    waitForSpinnerToDisappear(spinner);

    // Scroll to safe center position
    scrollToElement(placeorderbutton);

    // Wait until Selenium THINKS it's clickable
    waitForElementToBeClickable(placeorderbutton);

    try {
        // Normal Selenium click
        placeorderbutton.click();
    } catch (ElementClickInterceptedException e) {
        // 🔥 Guaranteed click when UI overlays lie
        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("arguments[0].click();", placeorderbutton);
    }

    return new ConfirmationPage(driver);
}


}
