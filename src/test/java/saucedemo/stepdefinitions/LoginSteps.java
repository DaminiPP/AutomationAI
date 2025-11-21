package saucedemo.stepdefinitions;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.openqa.selenium.WebDriver;
import org.testng.Assert;
import saucedemo.driver.DriverFactory;
import saucedemo.pages.LoginPage;
import saucedemo.pages.ProductsPage;
import saucedemo.utils.Verify;

public class LoginSteps {
    WebDriver driver;
    LoginPage loginPage;
    ProductsPage productsPage;

    @Given("I open the application")
    public void i_open_the_application() {
        driver = DriverFactory.getDriver();
        driver.get("https://www.saucedemo.com/");
        loginPage = new LoginPage(driver);
    }

    @When("I login with username {string} and password {string}")
    public void i_login_with_username_and_password(String username, String password) {
        loginPage.enterUsername(username);
        loginPage.enterPassword(password);
        loginPage.clickLogin();
    }

    @Then("I should see the products page")
    public void i_should_see_the_products_page() {
        productsPage = new ProductsPage(driver);
        //String actualTitle = productsPage.driver.getTitle();
        //Assert.assertEquals(actualTitle, "Products", "User is not on Products Page!");
    }
}