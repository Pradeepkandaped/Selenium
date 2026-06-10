package scripts;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import generic.BaseClass;
import objectRepository.OrangehrmLoginPage;

public class OrangehrmLogin extends BaseClass {
	
	
	
	@DataProvider
	public Object[][] getData()
	{
		return new Object[][] {
			{"Admin",""}
		};
	}
	
	
	@Test(dataProvider= ("getData"))
	public void loginScript(String userName, String password)
	{
		OrangehrmLoginPage olp = new OrangehrmLoginPage(driver);
		olp.enterUsername(userName);
		olp.enterPassword(password);
		olp.clickLoginButton();
	    WebElement actual=	driver.findElement(By.xpath("//h6[text()='Dashboard']"));
	    WebElement expected = driver.findElement(By.xpath("//h6[text()='Dashboard']"));
		Assert.assertEquals(actual, expected);
	}

}
