package Parallel_Exicution;

import org.testng.annotations.Test;

public class Class_A {

	@Test
	public void testLogin() {
		System.out.println("Login Test: "
				+ Thread.currentThread().getId());
	}

	@Test
	public void testLogout() {
		System.out.println("Logout Test: "
				+ Thread.currentThread().getId());
	}

}
