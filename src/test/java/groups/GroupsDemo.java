package groups;

import org.testng.annotations.Test;

public class GroupsDemo {

	@Test(groups = { "regression" })
	public void testa() {

		System.out.println("A");
	}

	@Test(groups = { "regression", "sanity" })
	public void testb() {
		System.out.println("B");
	}

	@Test(groups = { "smoke" })
	public void testc() {
		System.out.println("C");
	}

	@Test(groups = { "functional" })
	public void testd() {
		System.out.println("D");
	}

}
