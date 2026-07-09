package assertions;

import org.testng.Assert;
import org.testng.annotations.Test;

public class HardAsserts {

	@Test
	public void demo() {
		Assert.assertTrue(10 > 5, "True");
		System.out.println("Passed");
		Assert.assertTrue(10 > 2);
		System.out.println("Passed");
		Assert.fail();
		String name = "Arun";
		String job = null;
		Assert.assertNotNull(name, "not null");
		Assert.assertNull(job);
		Assert.assertEquals(name, "Arun");
		Assert.assertNotEquals(name, "arun");
		Assert.fail();
	}

}
