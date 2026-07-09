package listeners;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

@Listeners(MyListener.class)
public class ListenersDemo {
	static WebDriver driver;

	@BeforeTest
	public void launchBrowser() {
		driver = new ChromeDriver();
		driver.manage().window().maximize();

	}

	@Test(priority = 1)

	public void verifyTitle() {
		driver.get("https://testkru.com/Elements/TextMessages");
		String title = driver.getTitle();
		Assert.assertEquals(title, "Texts Messages");
	}

	@Test(priority = 2)
	public void locateElement() {
		WebElement element = driver.findElement(By.id("UnderlinedTex"));
		System.out.println(element.getText());
	}

	@AfterTest
	public void closeBroswer() {
		driver.quit();
	}

}
