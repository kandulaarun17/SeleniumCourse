package parallel;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

public class LoginModule {
	String url = "https://omayo.blogspot.com/";
	WebDriver driver;

	@BeforeClass
	public void launchBrowser() {
		driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get(url);
	}

	@AfterClass
	public void tearDown() {
		driver.quit();
	}

	@Test
	public void testa() {
		WebElement l1 = driver.findElement(By.linkText("Blogger"));
		Assert.assertTrue(l1.isDisplayed());
	}

	@Test
	public void testb() {
		WebElement l2 = driver.findElement(By.linkText("SeleniumTutorial"));
		Assert.assertTrue(l2.isDisplayed());
	}

}
