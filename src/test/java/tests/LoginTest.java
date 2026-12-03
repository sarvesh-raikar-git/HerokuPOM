package tests;

import static org.testng.Assert.assertEquals;


import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.net.OlderWindowsVersionEphemeralPortDetector;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import BaseTest.BaseTest;
import pages.LoginPage;
import pages.SecureAreaPage;
import utils.ConfigReader;

public class LoginTest extends BaseTest {
	
	@Test
	public void validLoginTest() {
		LoginPage loginPage = new LoginPage(driver);
		SecureAreaPage securearea = loginPage.login(ConfigReader.get("username"), ConfigReader.get("password"));
		Assert.assertEquals(securearea.getHeading(), "Secure Area");
		Assert.assertTrue(securearea.getFlashMessage().contains("You logged into a secure area!"));
	}
	
	@Test
	public void invalidUsernameTest() {
		LoginPage loginPage = new LoginPage(driver);
		loginPage.login("wronguser", "SuperSecretPassword!");
		Assert.assertTrue(loginPage.getFlashMessage().contains("Your username is invalid!"));
	}
	
	@Test
	public void invalidPasswordTest() {
		LoginPage loginPage = new LoginPage(driver);
		loginPage.login("tomsmith", "wrongpass");
		Assert.assertTrue(loginPage.getFlashMessage().contains("Your password is invalid!"));
	}
	
	@Test
	public void emptyLoginTest() {
		LoginPage loginPage = new LoginPage(driver);
		loginPage.clickLogin();
		Assert.assertTrue(loginPage.getFlashMessage().contains("Your username is invalid!"));
	}
}
