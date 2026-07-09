package parallel;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

public class ByInstances {
	WebDriver driver;
	String browser;
	String url = "https://practice-automation.com/form-fields/";

	public ByInstances(String browser) {
		this.browser = browser;
	}

	@BeforeClass
	public void launchBrowser() {
		if (browser.equalsIgnoreCase("chrome")) {
			driver = new ChromeDriver();
			driver.get(url);
		} else if (browser.equalsIgnoreCase("firefox")) {
			driver = new FirefoxDriver();
			driver.get(url);
		}

	}

	@Test
	public void verifyTitle() {
		String expected = driver.getTitle();
		Assert.assertEquals(driver.getTitle(), expected);
	}

	@Test
	public void verifyBtn() {
		WebElement btn = driver.findElement(By.id("submit-btn"));
		Assert.assertTrue(btn.isDisplayed());
	}

	@AfterClass
	public void tearDown() {
		driver.quit();
	}
}
