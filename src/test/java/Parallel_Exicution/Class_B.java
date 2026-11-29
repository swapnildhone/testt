package Parallel_Exicution;

import org.testng.annotations.Test;

public class Class_B {
	

    @Test
    public void testHomePage() {
        System.out.println("Home Test: "
                + Thread.currentThread().getId());
    }

    @Test
    public void testProfile() {
        System.out.println("Profile Test: "
                + Thread.currentThread().getId());
    }

}
