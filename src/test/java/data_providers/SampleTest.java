package data_providers;

import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class SampleTest {

	@Test(dataProvider = "sameclass")
	public void testa(String param) {
		System.out.println("Test " + param + " is Executed");
	}

	@DataProvider(name = "sameclass")
	public Object[][] provideData() {
		return new Object[][] { { "A" }, { "B" }, { "C" } };

	}

	@Test(dataProvider = "separateclass", dataProviderClass = SeparateClass.class, priority = 2)
	public void login(String username, String pwd) {
		System.out.println(username + "->" + pwd);
	}

	@Test(dataProvider = "excel", dataProviderClass = ExternalData.class, priority = 3,enabled=false)
	public void employeeData(String name, String salary) {
		System.out.println(name + " " + salary);
	}

}
