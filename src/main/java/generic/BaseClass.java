package generic;

import java.net.URI;
import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.edge.EdgeOptions;
import org.openqa.selenium.remote.RemoteWebDriver;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.*;

import fileUtility.PropertiesClass;
import javaUtility.DriverManager;

import org.testng.Reporter;
//import org.testng.Reporter;
//import org.testng.annotations.BeforeClass;
//import org.testng.annotations.Optional;
//import org.testng.annotations.Parameters;

public class BaseClass {
  
	public static WebDriver driver;
	public WebDriverWait wait;
	public String excelPath;
	public static String xml_Path;
	
	public final String pptFiles="config.properties";
	
	@Parameters({"env"})
	@BeforeClass
	public void preCondition(@Optional(pptFiles)String env)
	{
		 xml_Path="./"+env;
		Reporter.log("Read data from :"+xml_Path);
		String Grid=PropertiesClass.getProperty(xml_Path, "GRID");
		String Grid_URL=PropertiesClass.getProperty(xml_Path, "GRIDURL");
		String Browser = PropertiesClass.getProperty(xml_Path, "BROWSER");
		String APP=PropertiesClass.getProperty(xml_Path, "APP");
		int ITO = Integer.parseInt(PropertiesClass.getProperty(xml_Path, "ITO"));
		int ETO = Integer.parseInt(PropertiesClass.getProperty(xml_Path, "ETO"));
		excelPath=PropertiesClass.getProperty(xml_Path,"Excel_Data1.xlsx");
	
	  
	    if(Grid.equals("yes"))
	    {
	    	if(Browser.equals("chrome")) {
	    		try {
	    			
	    		Reporter.log("Open chrome browser in remote", true);
	    		ChromeOptions options = new ChromeOptions();
	    		URI url=new URI(Grid_URL);
	    		driver=new RemoteWebDriver(url.toURL(),options);
	    		DriverManager.setDriver(driver);
	    		
	    	   }
	    		catch(Exception e) {
	    			e.printStackTrace();
	    		}
	      }
	    	else if(Browser.equals("edge"))
	    	{  
	    	   try {
	    		Reporter.log("Open chrome browser in remote", true);
	    		EdgeOptions options =new EdgeOptions();
	    		URI url= new URI(Grid_URL);
	    		driver= new RemoteWebDriver(url.toURL(),options);
	    		DriverManager.setDriver(driver);
	    	}
	    	   catch(Exception e) {
	    		   e.printStackTrace();
	    	   }
	     }
	  }
	    else {
	    	   if(Browser.equals("chrome")) {
	    		   try {
	    			  // ChromeOptions options=new ChromeOptions();
	    			   //URI url= new URI(Grid_URL);
	    			  // RemoteWebDriver driver = new RemoteWebDriver(url.toURL(),options);
	    			   Reporter.log("Open Browser Locally",true);
	    			   driver=new ChromeDriver();
	    			   DriverManager.setDriver(driver);
	    			   
	    		   }
	    		   catch(Exception e) {
	    			   e.printStackTrace();
	    		   }
	    	   }
	    	   else if(Browser.equals("Edge")) {
	    		   try {
	    			   //EdgeOptions options = new EdgeOptions();
	    			   //URI url= new URI(Grid_URL);
	    			   //RemoteWebDriver driver= new RemoteWebDriver(url.toURL(),options);
	    			   Reporter.log("Open Browser Locally",true);
	    			   driver=new EdgeDriver();
	    			   DriverManager.setDriver(driver);
	    		   }
	    		   catch(Exception e){
	    			   e.printStackTrace();
	    		   }
	    	   }
	    }
	    
	    driver.manage().window().maximize();
	    driver.get(APP);
	    driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(ITO));
	    wait = new WebDriverWait(driver,Duration.ofSeconds(ETO));
  }
	
	@AfterClass
	public void postCondition() {
		//driver.quit();
	}
}
