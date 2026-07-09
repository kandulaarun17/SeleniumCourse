package factory;

import org.testng.annotations.Factory;

public class FactoryClass {
	@Factory
	public static Object[] createObjects() {
		return new Object[] { new FactoryDemo("chrome"), new FactoryDemo("firefox") };
	}

}
