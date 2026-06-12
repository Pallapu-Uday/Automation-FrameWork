package testng;

import org.testng.Reporter;
import org.testng.annotations.Test;

public class TestNGExample {
	@Test
	public void register() {
		Reporter.log("Register",true);
	}
	
}
