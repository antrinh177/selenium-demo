package pages;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.support.ui.ExpectedConditions;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.TimeoutException;

public class BasePage {
	
	private static final Logger log = LogManager.getLogger(BasePage.class);
	protected final WebDriver driver;
    protected final WebDriverWait wait;

    public BasePage(WebDriver driver) {

        this.driver = driver;

        this.wait = new WebDriverWait(
            driver, Duration.ofSeconds(5)
        );
    }

    public WebElement waitForVisible(By locator) {

    	try {
            return wait.until(
                ExpectedConditions.visibilityOfElementLocated(locator)
            );
        } catch (TimeoutException e) {
            log.error("Element not visible: {}", locator);
            throw e;
        }
    }

    public void click(By locator) {

    	try {
            wait.until(
                ExpectedConditions.elementToBeClickable(locator)
            ).click();

        } catch (TimeoutException e) {
            log.error("Element not clickable: {}", locator);
            throw e;
        }
    }

    public void type(By locator, String value) {

        WebElement element = waitForVisible(locator);

        element.clear();
        element.sendKeys(value);
    }

    public String getText(By locator) {

        return waitForVisible(locator).getText();
    }


}
