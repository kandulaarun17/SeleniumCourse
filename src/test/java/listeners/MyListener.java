package listeners;

import java.io.IOException;

import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

public class MyListener implements ITestListener {

	@Override
	public void onTestStart(ITestResult result) {
		System.out.println("Test Method started" + result.getName());
	}

	@Override
	public void onTestSuccess(ITestResult result) {
		System.out.println("Test Case Passed" + result.getName());
	}

	@Override
	public void onTestFailure(ITestResult result) {
		System.out.println("Test Case Failed" + result.getName());
		try {
			Capture.captureScreenshot(result.getName());
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}

	@Override
	public void onTestSkipped(ITestResult result) {
		System.out.println("Test Case Skipped" + result.getName());
	}

	@Override
	public void onStart(ITestContext context) {
		System.out.println("Test Execution Started" + context.getName());
	}

	@Override
	public void onFinish(ITestContext context) {
		System.out.println("Test Execution Completed" + context.getName());
	}

}
