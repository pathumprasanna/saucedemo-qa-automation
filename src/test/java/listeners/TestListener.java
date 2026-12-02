
package listeners;

import org.openqa.selenium.WebDriver;
import base.BaseTest;
import org.testng.ITestListener;
import org.testng.ITestResult;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.OutputType;

import java.io.File;
import java.nio.file.Files;
import java.nio.file.StandardCopyOption;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import reports.ExtentManager;
import com.aventstack.extentreports.MediaEntityBuilder;

public class TestListener implements ITestListener {

    private static final Logger logger =
            LogManager.getLogger(TestListener.class);

    private ExtentReports extentReports =
            ExtentManager.getInstance();

    private ThreadLocal<ExtentTest> extentTest =
            new ThreadLocal<>();

    @Override
    public void onTestStart(ITestResult result) {

        logger.info("TEST STARTED: {}", result.getName());

        ExtentTest test =
                extentReports.createTest(result.getName());

        extentTest.set(test);
    }

    @Override
    public void onTestSuccess(ITestResult result) {

        logger.info("TEST PASSED: {}", result.getName());

        extentTest.get().pass("Test Passed");
    }

    @Override
    public void onTestFailure(ITestResult result) {

        logger.error("TEST FAILED: {}", result.getName());

        extentTest.get().fail(result.getThrowable());

        Object testClass = result.getInstance();
        WebDriver driver = ((BaseTest) testClass).driver;

        if (driver == null) {
            logger.error("Screenshot not captured: WebDriver is null");
            return;
        }

        try {
            File screenshot = ((TakesScreenshot) driver)
                    .getScreenshotAs(OutputType.FILE);

            File screenshotDir = new File("screenshots");

            if (!screenshotDir.exists()) {
                screenshotDir.mkdirs();
            }

            File destination = new File(
                    screenshotDir,
                    result.getName() + "_" +
                            System.currentTimeMillis() + ".png"
            );

            Files.copy(
                    screenshot.toPath(),
                    destination.toPath(),
                    StandardCopyOption.REPLACE_EXISTING
            );

            logger.info(
                    "Screenshot saved: {}",
                    destination.getAbsolutePath()
            );
            extentTest.get().fail(
                    "Screenshot of failed test",
                    MediaEntityBuilder.createScreenCaptureFromPath(
                            destination.getAbsolutePath()
                    ).build()
            );

        } catch (Exception e) {
            logger.error("Failed to capture screenshot", e);
        }
    }

    @Override
    public void onTestSkipped(ITestResult result) {

        logger.warn("TEST SKIPPED: {}", result.getName());

        extentTest.get().skip("Test Skipped");
    }

    @Override
    public void onFinish(
            org.testng.ITestContext context) {

        extentReports.flush();

        logger.info("Extent Report generated successfully");
    }
}
