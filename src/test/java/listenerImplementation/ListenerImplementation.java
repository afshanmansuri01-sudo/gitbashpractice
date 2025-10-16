package listenerImplementation;
import java.util.Date;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;

import BasrClass.BaseClass;

import javax.naming.ldap.ExtendedRequest;
import com.aventstack.extentreports.ExtentReports;

import org.junit.Test;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.testng.ISuite;
import org.testng.ISuiteListener;
import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

public class ListenerImplementation implements ITestListener,ISuiteListener {
	
	ExtentReports report;
	Extentest test;
	
	
      String testName;
      String time = new Date().toString().replace(" ","_").replace(":","_");


	@Override
	public  void onStart(ISuite suite) {
		ExtentSparkReporter spark = new ExtentSparkReporter(".//advanceReport/report"+time+".html");
		spark.config().setDocumentTitle("google Test");
		spark.config().setReportName("Erroe Report");
		
		report= new ExtentReport();
		report.attachReport(spark);
		report.setSystemInfo("os","windows 10");
		report.setSystemInfo("browser", "Ccchrome");
		}

	@Override
	public void onFinish(ISuite suite) {
		report.flush();
		
	}

	@Override
	public void onTestStart(ITestResult result) {
        testName=result.getMethod().getMethodName();
        report.create(testName);
        test.log(Status.info,testName+"started" );
        
	}

	@Override
	public void onTestSuccess(ITestResult result) {
	test.log(Status.PASS,testName+"passed");
	
		
	}

	@Override
	public void onTestFailure(ITestResult result) {
    test.log(status.FAIL,testNAme+"Filed");
    TakesScreenshot ts = (TakesScreenshot) BaseClass.sdriver;
     String  filePath =ts.getScreenshotAs(OutputType.BASE64);
    test.addScreenCaptureBase64string(filePath,testNAme);
    
	}

	@Override
	public void onTestSkipped(ITestResult result) {
		
		test.log(Status.SKIP,testName+"skipped")	;
	
	}

	@Override
	public void onTestFailedButWithinSuccessPercentage(ITestResult result) {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void onStart(ITestContext context) {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void onFinish(ITestContext context) {
		// TODO Auto-generated method stub
		
	}}
