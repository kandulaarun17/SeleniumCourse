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

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;

public class ExtentReportsDemo {
	WebDriver driver;
	ExtentReports extent;
	ExtentSparkReporter spark;
	ExtentTest test;

	@BeforeClass
	public void launchBrowser() {

		spark = new ExtentSparkReporter("Reports/ExtentReport.html");

		extent = new ExtentReports();
		extent.attachReporter(spark);

		extent.setSystemInfo("Tester", "Arun");
		extent.setSystemInfo("Browser", "Chrome");

		driver = new ChromeDriver();

		Reporter.log("Browser launch successfully", true);

		driver.get("https://testkru.com/Elements/TextMessages");
	}

	@Test
	public void testa() {

		test = extent.createTest("Plain Text Validation");

		WebElement plainText = driver.findElement(By.id("plainText"));

		test.info("Finding Plain Text Element");

		Assert.assertTrue(plainText.isDisplayed());

		test.pass("Plain Text Displayed Successfully");
	}

	@Test
	public void testb() {

		test = extent.createTest("Bold Text Validation");

		WebElement boldText = driver.findElement(By.id("boldText"));

		test.info("Finding Bold Text Element");

		Assert.assertTrue(boldText.isDisplayed());

		test.pass("Bold Text Displayed Successfully");

	}

	@Test
	public void testc() {

		test = extent.createTest("Italic Text Validation");

		WebElement italicText = driver.findElement(By.id("italicText"));

		test.info("Finding Italic Text Element");

		Assert.assertTrue(italicText.isDisplayed());

		test.pass("Italic Text Displayed Successfully");
	}

	@AfterTest
	public void tearDown() {

		driver.quit();

		extent.flush();
	}
}
