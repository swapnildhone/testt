package TestNG_Test;

import org.testng.annotations.Test;

public class B {

	
	@Test(groups= {"test"})
	public void m1() {
		System.out.println("This I group m1");
	}
	
	@Test(groups= {"test"})
	public void m2() {
		System.out.println("This I group m2");
	}
	
	@Test(groups= {"Regression"})
	public void m3() {
		System.out.println("This I group m3");
	}
	
}
