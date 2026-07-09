package failed_tests;

import org.testng.Assert;
import org.testng.annotations.Test;

public class FailedTestsDemo {
	@Test
	public void testa() {
		Assert.assertTrue(false);
	}

	@Test
	public void testb() {
		Assert.assertTrue(true);
	}

	@Test
	public void testc() {
		Assert.assertFalse(true);
	}

}
