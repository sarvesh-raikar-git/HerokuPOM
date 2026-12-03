package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class LoginPage extends BasePage {

    @FindBy(id = "username")
    private WebElement usernameBox;

    @FindBy(id = "password")
    private WebElement passwordBox;

    @FindBy(css = "button[type='submit']")
    private WebElement loginButton;

    @FindBy(id = "flash")
    private WebElement flashMessage;

    public LoginPage(WebDriver driver) {
        super(driver);
    }

    public void enterUsername(String username) {
        type(usernameBox, username);
    }

    public void enterPassword(String password) {
        type(passwordBox, password);
    }

    public SecureAreaPage clickLogin() {
        click(loginButton);
        return new SecureAreaPage(driver);
    }

    public String getFlashMessage() {
        return getText(flashMessage);
    }

    public SecureAreaPage login(String username, String password) {
        enterUsername(username);
        enterPassword(password);
        return clickLogin();
    }
}