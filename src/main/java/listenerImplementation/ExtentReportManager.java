package listenerImplementation;

import java.io.File;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;
import org.testng.Reporter;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;

import fileUtility.PropertiesClass;
import generic.BaseClass;

public class ExtentReportManager extends BaseClass implements ITestListener

{
	public String reportPath;
	public String documentTitle;
	public String reportName;
	public String browserInfo;
	public String environmentInfo;
	public String testerInfo;
	public String reportPathSet="./report.properties";
	public ExtentSparkReporter sparkReporter;
	public ExtentReports reports;
	public ExtentTest test;
	public String reportsPath="./Reports/report.png";
	
	//public String report_Path() {
	
	//reportPathSet= (PropertiesClass.getProperty(xml_Path,"REPORTPATHSET"));
	
	//return reportPathSet;
	//}
	
	
    public void onStart(ITestContext context) {
    	//reportPathSet=(PropertiesClass.getProperty(xml_Path,"REPORTPATHSET"));
    	
    	//Reporter.log("Read from :"+reportPathSet);
    	File reportFile = new File(reportsPath);
    	reportFile.getParentFile().mkdirs(); // ensures Reports folder exists
    	//reportPath=PropertiesClass.getProperty(reportPathSet, "PATH");
    	documentTitle=PropertiesClass.getProperty(reportPathSet, "DOCUMENTTITLE");
    	reportName=PropertiesClass.getProperty(reportPathSet,"REPORTNAME");
    	browserInfo=PropertiesClass.getProperty(reportPathSet,"BROWSER");
    	environmentInfo=PropertiesClass.getProperty(reportPathSet, "ENVIRONMENT");
    	testerInfo=PropertiesClass.getProperty(reportPathSet, "TESTERNAME");
    	
    	
    	sparkReporter = new ExtentSparkReporter(reportsPath);
    	//sparkReporter = new ExtentSparkReporter(reportPath);
    	sparkReporter.config().setDocumentTitle(documentTitle);
    	sparkReporter.config().setReportName(reportName);
    	sparkReporter.config().setTheme(Theme.STANDARD);
    	
    	reports=new ExtentReports();
    	reports.attachReporter(sparkReporter);
    	reports.setSystemInfo("Browser Info",browserInfo);
    	reports.setSystemInfo("Environment Info", environmentInfo);
    	reports.setSystemInfo("Tester Info", testerInfo);
    	
    	
    }
    
    public void onTestStart(ITestResult result) {
    	ITestListener.super.onTestStart(result);
    }
    
    public void onTestFailure(ITestResult result) {
    	ITestListener.super.onTestFailure(result);
    	test=reports.createTest(result.getName());
    	test.log(Status.FAIL,"The Test is Failed:"+ result.getName());
    	test.log(Status.FAIL, "The Test is Failed:"+ result.getThrowable());
    	try {
    		TakesScreenshot t=(TakesScreenshot)driver;
    		File src=t.getScreenshotAs(OutputType.FILE);
    		File dest=new File("./Screenshots/report.png");
    		FileUtils.copyFile(src, dest);
    	}
    	catch(Exception e){
    		e.printStackTrace();
    	}
    }
    
    public void onTestSkipped(ITestResult result) {
    	ITestListener.super.onTestSkipped(result);
    	test=reports.createTest(result.getName());
    	test.log(Status.SKIP,"The Test is skipped"+ result.getName());
    }
    
    public void onTestPass(ITestResult result)
    {
    	ITestListener.super.onTestSuccess(result);
    	test=reports.createTest(result.getName());
    	test.log(Status.PASS,"The test is Passed:"+ result.getName());
    }
    
    public void onFinish(ITestContext context) {
		// TODO Auto-generated method stub
		ITestListener.super.onFinish(context);
		reports.flush();
	}

    
}
