package onkaracademy;

import org.testng.annotations.Test;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;

import org.testng.AssertJUnit;

import java.io.File;
import java.io.IOException;
import java.time.Duration;
import java.util.List;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;

import io.github.bonigarcia.wdm.WebDriverManager;
import onkaracademy.TestComponents.BaseTest;
import onkaracademy.pageobjects.CartPage;
import onkaracademy.pageobjects.CheckoutPage;
import onkaracademy.pageobjects.ConfirmationPage;
import onkaracademy.pageobjects.LandingPage;
import onkaracademy.pageobjects.OrderPage;
import onkaracademy.pageobjects.ProductCatalogue;

public class StandAloneTest extends BaseTest {
	String productName = "ADIDAS ORIGINAL";

	@Test
	public void submitorder() throws IOException, InterruptedException {
		
		String email = System.getProperty("email");
		String password = System.getProperty("password");

		ProductCatalogue productcatalogue = landingpage.LoginApplication(email, password);


		//ProductCatalogue productcatalogue = landingpage.LoginApplication("onkarsoundankar1996@gmail.com",
				//"onkar4321#A");

		List<WebElement> products = productcatalogue.getProductList();
		productcatalogue.addProductToCart(productName);
		CartPage cartpage = productcatalogue.gotoCart();

		Boolean match = cartpage.VerifyProductDisplayName(productName);
		Assert.assertTrue(match);
		CheckoutPage checkout = cartpage.gotocheckout();
		checkout.selectcountry();
		checkout.placeorder();
		ConfirmationPage CM = new ConfirmationPage(driver);
		String message = CM.getConfirmationMessage();
		AssertJUnit.assertTrue(message.equalsIgnoreCase("Thankyou for the order."));

	}

	// Verify AUTOMATION 8 is displayed in orders page

	@Test(dependsOnMethods = { "submitorder" })
	public void orderhistory() {
		ProductCatalogue productcatalogue = landingpage.LoginApplication("onkarsoundankar1996@gmail.com",
				"onkar4321#A");
		OrderPage orderspage = productcatalogue.gotoOrders();
		orderspage.VerifyOrderDisplay(productName);

	}

	

}
