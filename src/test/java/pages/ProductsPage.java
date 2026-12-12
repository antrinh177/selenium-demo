package pages;

import java.util.Properties;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class ProductsPage extends BasePage {

    private final By productsTitle;

    public ProductsPage(WebDriver driver, Properties loc) {

        super(driver);

        productsTitle = By.xpath(
            loc.getProperty("products_title")
        );
    }

    public String getProductsTitle() {

        return getText(productsTitle);
    }
}