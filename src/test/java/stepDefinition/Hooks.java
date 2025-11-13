package stepDefinition;

import io.cucumber.java.After;
import io.cucumber.java.Before;

public class Hooks {
	@Before("@DefaultUser")
	public void DefaultUserSetup() {
		System.out.println();
		System.out.println("Default user setup");
	}
	@Before("DDUser")
	public void DDUserSetup() {
		System.out.println();
		System.out.println("DD User setup");
	}
	@After
	public void tearDown() {
		System.out.println("Clear all details");
	}
}
