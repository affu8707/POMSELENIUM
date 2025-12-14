package afnanacademy.tests;

import java.io.File;
import java.io.IOException;
import java.time.Duration;
import java.util.HashMap;
import java.util.List;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import afnanacademy.TestComponents.BaseTest;
import afnanacademy.pageObjects.CartPage;
import afnanacademy.pageObjects.CheckoutPage;
import afnanacademy.pageObjects.ConfirmationPage;
import afnanacademy.pageObjects.LandingPage;
import afnanacademy.pageObjects.OrderPage;
import afnanacademy.pageObjects.ProductCatalogue;
//import afnanacademy.AbstractComponents.AbstractComponent;

public class StandAlone extends BaseTest {
	String productName = "ZARA COAT 3";

	@Test(dataProvider = "getData", groups = { "Purchase" })
	public void submitOrder(HashMap<String,String> input)
			throws IOException, InterruptedException {
		// TODO Auto-generated method stub

		//LandingPage landingpage = landingApplication();

		ProductCatalogue productcatalogue = landingpage.goToLoginApplication(input.get("email"), input.get("password"));

		// Now take the list of all product using some similarity

		List<WebElement> products = productcatalogue.getProductList();
		productcatalogue.addProductToCart(input.get("product"));

		// Here we are using JAVA streams method

		// until the loading button works

		// ng-animating

		// Now click on add to cart button and open cart

		CartPage cartPage = productcatalogue.goToCartPage();

		Boolean match = cartPage.verifyProductDisplay(input.get("product"));

		Assert.assertTrue(match);

		CheckoutPage checkoutpage = cartPage.goToCheckout();
		checkoutpage.selectCountry("india");
		ConfirmationPage confirmationpage = checkoutpage.submitOrder();

		// Thread.sleep(2000); // or better, wait for toast to disappear completely

		// Now we are clicking on check out button

		String confirmMessage = confirmationpage.verifyConfirmationMessage();
		Assert.assertTrue(confirmMessage.equalsIgnoreCase("THANKYOU FOR THE ORDER."));

	}

	// To verify ZARA COAT 3 is displaying in orders page

	@Test(dependsOnMethods = { "submitOrder" })
	public void orderHistoryTest() {
		ProductCatalogue productcatalogue = landingpage.goToLoginApplication("affu@gmail.com", "Afnan@123");
		OrderPage orderspage = productcatalogue.goToOrderPage();
		Assert.assertTrue(orderspage.verifyOrderDisplay(productName));

	}
	
	

	@DataProvider
	public Object[][] getData() throws IOException {
		
		/*HashMap<String,String> map = new HashMap<String,String>();
		map.put("email", "affu@gmail.com");
		map.put("password", "Afnan@123");
		map.put("product", "ZARA COAT 3");
		
		HashMap<String,String> map1 = new HashMap<String,String>();
		map1.put("email", "abid123@gmail.com");
		map1.put("password", "Affu@123");
		map1.put("product", "ADIDAS ORIGINAL");*/
		//return new Object[][] { { "affu@gmail.com", "", "ZARA COAT 3" },
				//{ "abid123@gmail.com", "Affu@123", "ADIDAS ORIGINAL" } };
		//Now the data is coming from JSON
		List<HashMap<String,String>> data = getJsonDataToMap("C:\\Users\\HP\\eclipse-workspace\\Ecommerce_tutorial_Revision\\src\\test\\java\\afnanacademy\\data\\PurchaseOrder.json");
		return new Object[][] {{data.get(0)},{data.get(1)}};

	}

}
