package testng;


import org.testng.TestNG;
import java.util.Collections;

public class RunGroups {
	    public static void main(String[] args) {

	        TestNG testng = new TestNG();
	        testng.setTestClasses(new Class[] { TestDemo.class});
	        // testng.setTestClasses(new Class[] { TestDemo.class });
	        testng.setGroups("Smoke");
	        testng.run();
	    }
}
