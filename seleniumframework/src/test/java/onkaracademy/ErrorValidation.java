package onkaracademy;

import org.testng.annotations.Test;
import org.testng.AssertJUnit;
import java.io.IOException;
import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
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
import onkaracademy.pageobjects.ProductCatalogue;

public class ErrorValidation extends BaseTest {

	@Test
	public void LoginErrorValidation() throws IOException, InterruptedException {
		String productName = "AUTOMATION 8";
		
		ProductCatalogue productcatalogue = landingpage.LoginApplication("onkarsoundankar1996@gmail.com",
				"onkar4321#A");
		//Assert.assertEquals("Incorrect email pass@@word.", landingpage.geterrormessage());
	}

}
