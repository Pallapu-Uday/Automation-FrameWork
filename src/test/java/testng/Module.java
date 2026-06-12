package testng;

import org.testng.Reporter;
import org.testng.annotations.Test;

public class Module {

	@Test(groups = {"Smoke","Regression"})
	public void m1() {
		
	Reporter.log("smoke",true);
	}

}
