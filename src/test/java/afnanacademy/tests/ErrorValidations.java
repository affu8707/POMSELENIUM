package afnanacademy.tests;

import java.io.IOException;
import java.util.List;

import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.Test;

import afnanacademy.TestComponents.BaseTest;
import afnanacademy.pageObjects.CartPage;

import afnanacademy.pageObjects.ProductCatalogue;

public class ErrorValidations extends BaseTest {
	@Test(groups= {"ErrorHandling"})
	public void LoginValidations() throws IOException, InterruptedException {
		// TODO Auto-generated method stub

		landingpage.goToLoginApplication("affu@gmail.com", "Afnan@12345");
		Assert.assertEquals("Incorrect email or password.", landingpage.getErrorMessage());
	}

	@Test
	public void productErrorValidation() throws InterruptedException {
		String productName = "ZARA COAT 3";
		ProductCatalogue productcatalogue = landingpage.goToLoginApplication("affu@gmail.com", "Afnan@123");

		// Now take the list of all product using some similarity

		List<WebElement> products = productcatalogue.getProductList();
		productcatalogue.addProductToCart(productName);

		// Here we are using JAVA streams method

		// until the loading button works

		// ng-animating

		// Now click on add to cart button and open cart

		CartPage cartPage = productcatalogue.goToCartPage();

		Boolean match = cartPage.verifyProductDisplay("ZARA COAT 33");

		Assert.assertFalse(match);

	}
}
