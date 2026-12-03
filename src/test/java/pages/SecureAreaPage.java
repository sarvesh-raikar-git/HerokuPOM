package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class SecureAreaPage extends BasePage {
	
	@FindBy(id = "flash")
	private WebElement flashMessage;
	
	@FindBy(xpath = "//i[text()=' Logout']")
	private WebElement logoutButton;
	
	@FindBy(tagName = "h2")
	private WebElement heading;
	
	public SecureAreaPage(WebDriver driver) {
		super(driver);
	} 
	
	public String getHeading() {
	    return getText(heading);
	}
	
	public String getFlashMessage() {
		return getText(flashMessage);
	}
	
	public LoginPage clickLogout() {
		click(logoutButton);
		return new LoginPage(driver);
	}
}
