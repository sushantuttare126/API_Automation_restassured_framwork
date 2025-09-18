package api.utilities;
/*

import java.io.File;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

import com.aventstack.extentreports.MediaEntityBuilder;
import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.markuputils.ExtentColor;
import com.aventstack.extentreports.markuputils.MarkupHelper;

public class CustomListener implements ITestListener {

    public void onTestStart(ITestResult result) {
        test = extent.createTest(result.getMethod().getDescription())
                     .assignAuthor("Sushant Uttare")
                     .assignCategory("Sanity")
                     .assignDevice("Windows");

        System.out.println("***** Starting Testcase: " + result.getMethod().getDescription() + " *****");
        Logger.info("***** Starting Testcase: " + result.getMethod().getDescription() + " *****");

        String name = IcccEnvParameters.ScreenShots + result.getName();
        File subFiles = new File(name);

        if (subFiles.mkdirs()) {
            System.out.println("Full directory structure created...");
        }
        else {
           // System.out.println("Oops!!! Something went wrong with file creation...");
        }

        @Override
        public void onTestSuccess(ITestResult result) {
            // Create a new test entry or use an existing one
            // test = extent.createTest(result.getName())
            //              .assignAuthor("Shailes Tyagi")
            //              .assignCategory("Regression Test Cases")
            //              .assignDevice("Windows");

            test.pass(result.getName());
            System.out.println("Testcase Passed");
            Logger.info("***** Testcase Passed *****");
        }

        @Override
        public void onTestFailure(ITestResult result) {
            // Optional: highlight test name in red
            // test.fail(MarkupHelper.createLabel(result.getName(), ExtentColor.RED));

            try {
                test.fail(result.getThrowable(),
                        MediaEntityBuilder.createScreenCaptureFromBase64String(getbase64()).build());
            } catch (Exception e) {
                e.printStackTrace();
            }

            test.log(Status.FAIL, result.getThrowable());
            System.out.println("Testcase Failed");

            testFailed(result.getMethod().getMethodName());

            Logger.info("***** Testcase Failed *****");
            Logger.info(result.getThrowable().toString());
        }

        @Override
        public void onTestSkipped(ITestResult result) {
            test.skip(result.getName());
            System.out.println("Testcase Skipped");
            Logger.info("***** Testcase Skipped *****");
        }
        @Override
        public void onTestFailedButWithinSuccessPercentage(ITestResult result) {
            // Not commonly used, but available if needed
        }

        @Override
        public void onStart(ITestContext context) {
            System.out.println("Starting Test Class: " + context.getName());
            // Initialize ExtentReports if needed here
        }

        @Override
        public void onFinish(ITestContext context) {
            System.out.println("Test Class Finished");
            // Flush the ExtentReports instance here
            extent.flush();
        }

        public String getbase64() {
            return ((TakesScreenshot) driver).getScreenshotAs(OutputType.BASE64);
        }
    }
}

*/
 