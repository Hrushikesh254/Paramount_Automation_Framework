package com.paramount.listerners;

import java.awt.Desktop;
import java.io.File;
import java.io.IOException;
import java.lang.reflect.Field;

import org.openqa.selenium.WebDriver;
import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;

import Utilities.ExtentReporter;
import Utilities.Utilities;

public class MyListeners implements ITestListener {

	ExtentReports extentReport;
	ExtentTest extentTest;

	@Override
	public void onStart(ITestContext context) {

		extentReport = ExtentReporter.generateExtentReport();
	}

	@Override
	public void onTestStart(ITestResult result) {

		extentTest = extentReport.createTest(result.getName());
		extentTest.log(Status.INFO, result.getName() + " started executing");
	}

	@Override
	public void onTestSuccess(ITestResult result) {

		extentTest.log(Status.PASS,
				result.getName() + " got successfully executed");
	}

	@Override
	public void onTestFailure(ITestResult result) {

	    WebDriver driver = null;

	    try {

	        Field field = result.getTestClass().getRealClass()
	                .getDeclaredField("driver");

	        field.setAccessible(true);

	        driver = (WebDriver) field.get(result.getInstance());

	    } catch (Exception e) {

	        e.printStackTrace();
	    }

	    String destinationScreenshotPath =
	            Utilities.captureScreenshot(driver, result.getName());

	    extentTest.addScreenCaptureFromPath(destinationScreenshotPath);

	    extentTest.log(Status.INFO, result.getThrowable());
	    extentTest.log(Status.FAIL,
	            result.getName() + " got failed");
	}

	@Override
	public void onFinish(ITestContext context) {

		extentReport.flush();

		String pathOfExtentReport =
				System.getProperty("user.dir")
				+ "\\test-output\\ExtentReports\\extentReport.html";

		File extentReport = new File(pathOfExtentReport);

		try {

			Desktop.getDesktop().browse(extentReport.toURI());

		} catch (IOException e) {

			e.printStackTrace();
		}
	}
}