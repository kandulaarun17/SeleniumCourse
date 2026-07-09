package Test_Attributes;

import org.testng.annotations.Test;

public class Priority {

	@Test(priority = -1, invocationCount = 5, description = "Login Module", enabled = false)
	public void testa() {
		System.out.println("Test A is Executed");
	}

	@Test(priority = 2, enabled = true)
	public void testb() {
		int i = 1 / 0;
		System.out.println("Test B is Executed" + i);
	}

	@Test(priority = 0, enabled = false, timeOut = 4000)
	public void testc() throws InterruptedException {
		Thread.sleep(3000);
	}

}
