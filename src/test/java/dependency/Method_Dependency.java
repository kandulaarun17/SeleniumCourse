package dependency;

import org.testng.annotations.Test;

public class Method_Dependency {

	@Test(timeOut = 4000)
	public void testa() throws InterruptedException {
		Thread.sleep(3000);
		System.out.println("A");
	}

	@Test(dependsOnMethods = { "testa" })
	public void testb() {
		System.out.println("B");
	}

	@Test(dependsOnMethods = { "testb" }, timeOut = 3000)
	public void testc() throws InterruptedException {
		Thread.sleep(2000);
		System.out.println("C");
	}

	@Test(dependsOnMethods = { "testa", "testc" })
	public void testd() {
		System.out.println("D");
	}

}
