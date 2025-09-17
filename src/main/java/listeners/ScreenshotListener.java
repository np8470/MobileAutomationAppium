package listeners;

import java.io.File;
import java.util.Date;

import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

import com.epam.reportportal.message.ReportPortalMessage;
import com.epam.reportportal.service.ReportPortal;
import com.epam.ta.reportportal.ws.model.log.SaveLogRQ;

import base.DriverManager;
import io.appium.java_client.AppiumDriver;
import utils.ScreenshotUtils;

public class ScreenshotListener implements ITestListener {

	
	/*
	 * @Override public void onTestFailure(ITestResult result) { AppiumDriver driver
	 * = DriverManager.getDriver(); if (driver != null) { File f =
	 * ScreenshotUtils.takeAndSave(driver, result.getName()); try { SaveLogRQ rq =
	 * new SaveLogRQ(); rq.setMessage("Failure screenshot: " + f.getName());
	 * rq.setLevel("ERROR"); rq.setTime(new Date()); SaveLogRQ.File file = new
	 * SaveLogRQ.File(); file.setName(f.getName());
	 * file.setContent(ScreenshotUtils.readAsBase64(f));
	 * file.setContentType("image/png"); rq.setFile(file); ReportPortal.emitLog(rq);
	 * } catch (Throwable t) { System.err.println("ReportPortal attach failed: " +
	 * t.getMessage()); } } }
	 */
	
	@Override
	public void onTestFailure(ITestResult result) {
	    AppiumDriver driver = DriverManager.getDriver();
	    if (driver != null) {
	        File screenshot = ScreenshotUtils.takeAndSave(driver, result.getName());
	        try {
	            if (screenshot != null) {
	                ReportPortal.emitLog(
	                    "Failure screenshot: " + screenshot.getName(),
	                    "ERROR",
	                    new Date(),
	                    screenshot
	                );
	            }
	        } catch (Throwable t) {
	            System.err.println("ReportPortal attach failed: " + t.getMessage());
	        }
	    }
	}


    @Override public void onTestStart(ITestResult result) { }
    @Override public void onTestSuccess(ITestResult result) { }
    @Override public void onTestSkipped(ITestResult result) { }
    @Override public void onTestFailedButWithinSuccessPercentage(ITestResult result) { }
    @Override public void onStart(ITestContext context) { }
    @Override public void onFinish(ITestContext context) { }
	
}
