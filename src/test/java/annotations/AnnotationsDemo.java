package annotations;

import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class AnnotationsDemo {
	@Test
	public void test1() {
		System.out.println("TC 01 is Executed");
	}

	@Test
	public void test2() {
		System.out.println("TC 02 is Executed");
	}

	@BeforeMethod
	public void bm() {
		System.out.println("Before Method");
	}

	@AfterMethod
	public void am() {
		System.out.println("After Method");
	}

	@BeforeClass
	public void bc() {
		System.out.println("Before Class");
	}

	@AfterClass
	public void ac() {
		System.out.println("After Class");
	}

	@BeforeTest
	public void bt() {
		System.out.println("Before Test");
	}

	@AfterTest
	public void at() {
		System.out.println("After Test");
	}

}
