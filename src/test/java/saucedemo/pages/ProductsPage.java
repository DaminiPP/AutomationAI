package saucedemo.pages;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import saucedemo.driver.DriverFactory;

public class ProductsPage {
    private final WebDriver driver;
    private final By productsTitle = By.cssSelector(".title"); // contains text "Products"
    private final By inventoryContainer = By.id("inventory_container");

    public ProductsPage(WebDriver driver) {
        this.driver = DriverFactory.getDriver();
    }

    public boolean isAtProductsPage() {
        try {
            return driver.findElement(inventoryContainer).isDisplayed()
                    && driver.findElement(productsTitle).getText().contains("Products");
        } catch (Exception e) {
            return false;
        }
    }
}
