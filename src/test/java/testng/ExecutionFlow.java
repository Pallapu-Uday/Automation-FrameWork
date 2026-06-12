package testng;

import org.testng.Reporter;
import org.testng.annotations.Test;

public class ExecutionFlow {
	
	@Test
	public void m1() {
		Reporter.log("outpu from m1");
	}
	
	@Test
	public void m2() {
		Reporter.log("outpu from m2");
	}
	
	@Test
	public void m3() {
		Reporter.log("outpu from m3");
	}
	@Test
	public void m4() {
		Reporter.log("outpu from m4");
	}
	
	@Test
	public void m5() {
		Reporter.log("outpu from m5");
	}
	

}
