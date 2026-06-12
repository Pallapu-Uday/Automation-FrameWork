package module1;

import java.time.Duration;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import pomclass.HomePage;

public class HomeTest {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		driver.get("https://demowebshop.tricentis.com/");
		
		HomePage hp = new HomePage(driver);
		WebElement registerLink = hp.getRegisterLink();
		registerLink.click();
		
		Thread.sleep(2);
		
		WebElement loginLink = hp.getLoginLink();
		loginLink.click();
		
		Thread.sleep(2);
		
		driver.quit();
	}

}
