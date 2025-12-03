package com.comcast.crm.listenerutility;

import java.io.File;
import java.io.IOException;
import java.util.Date;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.io.FileHandler;
import org.testng.ISuite;
import org.testng.ISuiteListener;
import org.testng.ITestListener;
import org.testng.ITestResult;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;
import com.comcast.crm.basetest.BaseClass;

public class LisImpClass implements ITestListener , ISuiteListener {
	public ExtentSparkReporter spark;
	public static  ExtentReports report;
	@Override
    public void onStart(ISuite suite) {
       System.out.println("Report configuartion");
       
       spark=new ExtentSparkReporter("./AdvanceReport/report.html");
		spark.config().setDocumentTitle("CRM Test Suite Results");
		spark.config().setReportName("CRM Report");
		spark.config().setTheme(Theme.DARK);
		
		//add ENV information & create test
		 report=new ExtentReports();
		report.attachReporter(spark);
		report.setSystemInfo("OS", "Windows-10");
		report.setSystemInfo("BROWSER", "CHROME-100");
    }

    @Override
    public void onFinish(ISuite suite) {
    	 System.out.println("Report backup");
    	 report.flush();
    }

    @Override
    public void onTestStart(ITestResult result) {
    	 System.out.println("========"+result.getMethod().getMethodName()+"=======START======");
    }

    @Override
    public void onTestSuccess(ITestResult result) {
    	 System.out.println("========"+result.getMethod().getMethodName()+"=======END======");
    }

    @Override
    public void onTestFailure(ITestResult result) {
    	String testName=result.getMethod().getMethodName();
    	String time=new Date().toString().replaceAll(" ", "_").replace(":", "_");
    	TakesScreenshot ts=(TakesScreenshot)BaseClass.sdriver;
		File srcFile=ts.getScreenshotAs(OutputType.FILE);
		File destFile=new File("./ScreenShots/"+testName+ "+"+time+".png");
		
		try {
			FileHandler.copy(srcFile, destFile);
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
    }
    @Override
    public void onTestSkipped(ITestResult result) {
        System.out.println("======== " + result.getMethod().getMethodName() + " ======= SKIPPED ======");
    }
    @Override
    public void onTestFailedButWithinSuccessPercentage(ITestResult result) {
        System.out.println("Test failed but within success percentage: " +
                result.getMethod().getMethodName());
    }
    @Override
    public void onTestFailedWithTimeout(ITestResult result) {
        System.out.println("Test failed due to timeout: " +
                result.getMethod().getMethodName());
 
    }
    
}
