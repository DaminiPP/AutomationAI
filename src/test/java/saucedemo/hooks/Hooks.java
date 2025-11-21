package saucedemo.hooks;


import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.Scenario;
import saucedemo.driver.DriverFactory;
import saucedemo.listeners.ExtentManager;
import saucedemo.utils.ConfigReader;
import saucedemo.utils.ScreenshotUtil;

public class Hooks {

    @Before
    public void beforeScenario(Scenario scenario) {
        DriverFactory.initDriver(ConfigReader.get("browser"));
        // Create an extent test entry for the scenario
        ExtentManager.createTest(scenario.getName());
        // open url
        DriverFactory.getDriver().get(ConfigReader.get("base.url"));
    }

    @After
    public void afterScenario(Scenario scenario) {
        try {
            if (scenario.isFailed()) {
                String path = ScreenshotUtil.takeScreenshot(scenario.getName().replaceAll(" ", "_"));
                if (path != null) {
                    ExtentManager.getTest().fail("Scenario failed, screenshot: " + path);
                }
            } else {
                ExtentManager.getTest().pass("Scenario passed");
            }
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            DriverFactory.quitDriver();
            ExtentManager.flush();
        }
    }
}
