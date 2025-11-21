package saucedemo;



import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;
import org.testng.annotations.Listeners;

@CucumberOptions(
        features = "src/test/resources/features",
        glue = {"saucedemo.stepdefinitions"},
        plugin = {"pretty", "json:target/cucumber-report.json", "html:target/cucumber-html-report.html"},
        monochrome = true,
        publish = false
)
@Listeners({ExtentTestNGListener.class})
public class RunCucumberTest extends AbstractTestNGCucumberTests {
    // If you want parallel execution, override scenarioProvider; keep default single-thread for now.
}
