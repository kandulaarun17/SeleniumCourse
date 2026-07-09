package assertions;

import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

public class SoftAsserts {
	@Test
	public void demo() {
		SoftAssert obj = new SoftAssert();
		obj.assertEquals("arun", "Arun");
		System.out.println("Executed");
		obj.assertAll();

	}
}
