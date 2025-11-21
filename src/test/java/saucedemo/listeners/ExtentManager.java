package saucedemo.listeners;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;

public class ExtentManager {
    private static ExtentReports extent;
    private static final ThreadLocal<ExtentTest> testThread = new ThreadLocal<>();

    public synchronized static ExtentReports getReporter() {
        if (extent == null) {
            ExtentSparkReporter html = new ExtentSparkReporter("target/extent-report/extent.html");
            html.config().setTheme(Theme.STANDARD);
            html.config().setDocumentTitle("SauceDemo Automation Report");
            html.config().setReportName("Login Module");
            extent = new ExtentReports();
            extent.attachReporter(html);
        }
        return extent;
    }

    public static ExtentTest createTest(String name) {
        ExtentTest t = getReporter().createTest(name);
        testThread.set(t);
        return t;
    }

    public static ExtentTest getTest() {
        return testThread.get();
    }

    public static void flush() {
        if (extent != null) extent.flush();
    }
}
