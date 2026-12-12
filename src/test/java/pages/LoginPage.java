package pages;

import java.util.Properties;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class LoginPage extends BasePage{

	private final By usernameInput;
    private final By passwordInput;
    private final By loginButton;

    public LoginPage(WebDriver driver, Properties loc) {

        super(driver);

        usernameInput = By.xpath(loc.getProperty("username"));
        passwordInput = By.xpath(loc.getProperty("password"));
        loginButton = By.xpath(loc.getProperty("login_btn"));
    }

    public void enterUsername(String username) {
        type(usernameInput, username);
    }

    public void enterPassword(String password) {
        type(passwordInput, password);
    }

    public void clickLogin() {
        click(loginButton);
    }

    public void login(String username, String password) {

        enterUsername(username);
        enterPassword(password);
        clickLogin();
    }

}
