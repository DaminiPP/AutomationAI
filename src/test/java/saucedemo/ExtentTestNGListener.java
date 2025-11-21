package saucedemo;

import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;
import saucedemo.listeners.ExtentManager;

public class ExtentTestNGListener implements ITestListener {
    @Override
    public void onStart(ITestContext context) { }

    @Override
    public void onFinish(ITestContext context) {
        ExtentManager.flush();
    }

    @Override
    public void onTestStart(ITestResult result) { }

    @Override
    public void onTestSuccess(ITestResult result) { }

    @Override
    public void onTestFailure(ITestResult result) { }

    @Override
    public void onTestSkipped(ITestResult result) { }

    @Override
    public void onTestFailedButWithinSuccessPercentage(ITestResult result) { }
}
