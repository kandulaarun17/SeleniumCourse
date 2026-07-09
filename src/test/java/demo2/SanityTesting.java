package demo2;

import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.Test;

public class SanityTesting {
	@Test
	public void Sanity() {
		System.out.println("Sanity Testing is called");
	}

	@BeforeSuite()
	public void bs() {
		System.out.println("Before Suite");
	}

	@AfterSuite()
	public void as() {
		System.out.println("After Suite");
	}
}
