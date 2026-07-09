package reports;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.Reporter;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

public class ReporterLogDemo {
	WebDriver driver;

	@BeforeClass
	public void launchBrowser() {
		driver = new ChromeDriver();
		Reporter.log("Browser launch sucessfully", true);
		String url = "https://testkru.com/Elements/TextMessages";
		driver.get(url);
	}

	@Test
	public void testa() {
		WebElement plainText = driver.findElement(By.id("plainText"));
		Assert.assertTrue(plainText.isDisplayed());
		Reporter.log("Located plain text element", true);

	}

	@Test
	public void testb() {
		WebElement boldText = driver.findElement(By.id("boldText"));
		Assert.assertTrue(boldText.isDisplayed());
		Reporter.log("Located bold text element", true);

	}

	@Test
	public void testc() {
		WebElement italicText = driver.findElement(By.id("italicText"));
		Assert.assertTrue(italicText.isDisplayed());
		Reporter.log("Located italic text element", false);

	}

	@AfterTest
	public void tearDown() {
		driver.quit();
	}

}
