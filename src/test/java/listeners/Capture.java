package listeners;

import java.io.File;
import java.io.IOException;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;

import com.google.common.io.Files;

public class Capture {

	static File captureScreenshot(String fileName) throws IOException {
		TakesScreenshot ts = (TakesScreenshot) ListenersDemo.driver;
		File src = ts.getScreenshotAs(OutputType.FILE);
		File dest = new File("D:\\Selenium\\TestNG\\FailedTestsScreenshots\\" + fileName + ".jpg");
		Files.copy(src, dest);
		return dest;

	}

}
