package pages;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class BasePage {

	protected final WebDriver driver;
    protected final WebDriverWait wait;

    public BasePage(WebDriver driver) {

        this.driver = driver;

        this.wait = new WebDriverWait(
            driver, Duration.ofSeconds(5)
        );
    }

    public WebElement waitForVisible(By locator) {

        return wait.until(
            ExpectedConditions.visibilityOfElementLocated(locator)
        );
    }

    public void click(By locator) {

        wait.until(
            ExpectedConditions.elementToBeClickable(locator)
        ).click();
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
