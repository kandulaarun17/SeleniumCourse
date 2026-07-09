package data_providers;

import org.testng.annotations.DataProvider;

public class SeparateClass {
	@DataProvider(name = "separateclass")
	public Object[][] provideData() {
		return new Object[][] { { "admin", "admin123" }, { "admin", "wrongpwd" } };
	}
}
