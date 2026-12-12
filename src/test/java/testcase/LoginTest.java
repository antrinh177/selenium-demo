package testcase;

import org.testng.Assert;
import org.testng.annotations.Test;

import base.BaseTest;
import pages.LoginPage;
import pages.ProductsPage;
import utilities.ReadExcelData;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class LoginTest extends BaseTest {
	
	private static final Logger log = LogManager.getLogger(LoginTest.class);
	
	@Test(
		groups = {"smoke", "regression"},
		dataProviderClass=ReadExcelData.class,
		dataProvider="testdata")
	public void verifySuccessfulLogin(String username, String password) {
		
		log.info("Starting login test for user: {}", username);
		
		LoginPage loginPage = new LoginPage(driver, loc);
	    ProductsPage productsPage = new ProductsPage(driver, loc);

	    // Perform login
		loginPage.login(username, password);

		// Verify successful login
        Assert.assertEquals(
            productsPage.getProductsTitle(),
            "Products",
            "Login failed"
        );

        log.info("Login successful");
	}
}
