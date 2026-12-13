package listeners;

import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;

import utilities.ExtentReportManager;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;

import base.BaseTest;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;


public class TestListener implements ITestListener {
	
	private static final Logger log = LogManager.getLogger(TestListener.class);

    private ExtentReports extent =
        ExtentReportManager.getReport();

    private ExtentTest test;

    @Override
    public void onTestStart(ITestResult result) {

    	String testName = result.getName();

        Object[] parameters = result.getParameters();

        if (parameters.length > 0) {
            testName += " - " + parameters[0];
        }

        test = extent.createTest(testName);
        
        log.info("Test execution started: {}", result.getName());
        test.info("Test execution started");
    }

    @Override
    public void onTestSuccess(ITestResult result) {
    	
    	log.info("Test passed: {}", result.getName());
        test.pass("Test passed successfully");
    }

    @Override
    public void onTestFailure(ITestResult result) {
    	
    	log.error("Test failed: {}", result.getName(), result.getThrowable());
        test.fail("Test failed");
        test.fail(result.getThrowable());
        
        try {

            if (BaseTest.driver instanceof TakesScreenshot) {

                String screenshot =
                    ((TakesScreenshot) BaseTest.driver)
                        .getScreenshotAs(OutputType.BASE64);

                test.addScreenCaptureFromBase64String(
                    screenshot,
                    "Failure Screenshot"
                );
            }

        } catch (Exception e) {

            test.warning("Unable to capture screenshot: "
                + e.getMessage());
        }
    }

    @Override
    public void onTestSkipped(ITestResult result) {

        if (test == null) {
            test = extent.createTest(result.getName());
        }
        
        log.info("Test skipped: {}", result.getName());
        test.skip("Test skipped");
    }

    @Override
    public void onFinish(ITestContext context) {

        extent.flush();
    }
}