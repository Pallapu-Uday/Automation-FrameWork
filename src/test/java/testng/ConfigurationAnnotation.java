package testng;

import org.testng.Reporter;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.Test;

public class ConfigurationAnnotation {
	
	@BeforeSuite
	public void bs() {
		Reporter.log("DB conn",true);
	}
	
	@BeforeClass
	public void bc() {
		Reporter.log("Open the browser",true);
	}
	
	@BeforeMethod
	public void bm() {
		Reporter.log("login process",true);
	}
	
	@Test
	public void test1() {
		Reporter.log("send photos",true);
	}
	
	@AfterMethod
	public void am() {
		Reporter.log("logout",true);
	}
	@AfterClass
	public void ac() {
		Reporter.log("close the browser",true);
	}
	
	@AfterSuite
	public void as() {
		Reporter.log("close DB conn",true);
	}

}
