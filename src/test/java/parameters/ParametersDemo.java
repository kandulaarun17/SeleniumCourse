package parameters;

import org.testng.annotations.Optional;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

public class ParametersDemo {

	@Test
	@Parameters({ "browser" })
	public void testa(String browser) {
		System.out.println(browser);

	}

	@Test
	@Parameters({ "username", "password" })
	public void testb(String username, @Optional("admin123") String password) {
		System.out.println("Username: " + username + " Password: " + password);
	}

}
