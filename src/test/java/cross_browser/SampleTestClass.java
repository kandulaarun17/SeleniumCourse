package cross_browser;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

public class SampleTestClass {
	WebDriver driver;

	@BeforeClass
	@Parameters({ "browser" })
	public void launchBrowser(String browser) {
		if (browser.equalsIgnoreCase("chrome")) {
			driver = new ChromeDriver();

		} else if (browser.equalsIgnoreCase("edge")) {
			driver = new EdgeDriver();

		} else if (browser.equalsIgnoreCase("firefox")) {
			driver = new FirefoxDriver();

		}
	}

	@AfterClass
	public void tearDown() {
		driver.quit();
	}

	@Test
	public void sampleA() {
		System.out.println("Sample Test A Executed");
	}

	@Test
	public void sampleB() {
		System.out.println("Sample Test B Executed");
	}
}
