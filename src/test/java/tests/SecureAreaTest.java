package tests;

import org.testng.Assert;
import org.testng.annotations.Test;

import BaseTest.BaseTest;
import pages.LoginPage;
import pages.SecureAreaPage;

public class SecureAreaTest extends BaseTest {
	
	@Test
	public void logoutTest() {
		LoginPage loginPage = new LoginPage(driver);
		SecureAreaPage securearea = loginPage.login("tomsmith", "SuperSecretPassword!");
		LoginPage logout = securearea.clickLogout();
		Assert.assertTrue(logout.getFlashMessage().contains("You logged out of the secure area!"));
	}
	
	@Test
	public void secureAreaHeadingTest() {
		LoginPage loginPage = new LoginPage(driver);
		SecureAreaPage securearea = loginPage.login("tomsmith", "SuperSecretPassword!");
		Assert.assertTrue(securearea.getHeading().contains("Secure Area"));
	}
	
}
