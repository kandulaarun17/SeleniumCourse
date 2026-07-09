package parallel;

import org.testng.annotations.Factory;

public class FactoryImpl {

	@Factory
	public Object[] createInstances() {
		return new Object[] { new ByInstances("chrome"), new ByInstances("firefox") };
	}

}
