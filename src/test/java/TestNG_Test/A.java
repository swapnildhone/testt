package TestNG_Test;

import org.testng.annotations.Test;

import java.util.Comparator;
import java.util.HashMap;
import org.testng.Assert;
import org.testng.asserts.SoftAssert;
import java.util.LinkedHashMap;
public class A {

	@Test(groups= {"test"})
	public void ATestMethod() {
		System.out.println("This I group 1");
	}
	
	@Test(groups= {"test"})
	public void BTestMethod() {
		System.out.println("This I group 2");
	}
	
	@Test(groups= {"Regression"})
	public void test() {
		System.out.println("This I group 2");
	}
	
	@Test(groups= {"Regression"})
	public static boolean Palendrone() {
		String name ="qwesdewq";
		int a=0;
		int b=name.length()-1;
		
		while(a<b) {
			if(name.charAt(a++) != name.charAt(b--)) {
				System.out.println("false");
				SoftAssert softAssert = new SoftAssert();

		        softAssert.assertEquals("Google", "Amazon");
				Assert.assertEquals("Google", "Amazon");
				return false;
			}
		}
		System.out.println("true");
		return true;
	}
	
	public static void duplicateCharchter() {
		String str = "automation";

        HashMap<Character, Integer> map = new HashMap<>();
        LinkedHashMap<Character, Integer> map1 = new LinkedHashMap<>();

        for (char ch : str.toCharArray()) {
        	System.out.println(map.getOrDefault(ch, 0));
            map.put(ch, map.getOrDefault(ch, 0) + 1);
        }
//        Comparator<String> byLength = (a, b) -> Integer.compare(a.length(), b.length());
//        System.out.println(map);
    }
	
//	Comparator<String> byLength = (a, b) -> Integer.compare(a.length(), b.length());
	
	public static void main(String[] args) {
		duplicateCharchter();
//		Palendrone();
	}
	
//	(String a, String b) -> { return Integer.compare(a.length(), b.length()); }
	
	
}
