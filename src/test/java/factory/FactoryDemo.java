package factory;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.Test;

public class FactoryDemo {
	private String browser;

	public FactoryDemo(String browser) {
		this.browser = browser;
	}

	@Test
	public void testa() {
		if (browser.equalsIgnoreCase("chrome")) {
			WebDriver driver = new ChromeDriver();
			System.out.println("Chrome Exectution");
			driver.quit();
		} else if (browser.equalsIgnoreCase("firefox")) {
			WebDriver driver = new FirefoxDriver();
			System.out.println("Firefox Exectution");
			driver.quit();
		}
	}
}
