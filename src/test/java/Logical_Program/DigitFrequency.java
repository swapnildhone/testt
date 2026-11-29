package Logical_Program;

import org.testng.annotations.Test;

public class DigitFrequency {
	
	@Test
	static void firstCharUpper(){
		 String sentence = "java is fun to learn";
		 String[] words = sentence.split(" ");
		 StringBuilder b=new StringBuilder();
		 for(String word:words) {	
			b.append(Character.toUpperCase(word.charAt(0))).append(word.substring(1)).append(" ");
		 }
		 System.out.println(b.toString());
	}
	
	@Test
	public static void TitleCase() {
		String sentence = "java is fun to learn";
		String[] words = sentence.split(" ");
//		StringBuilder sb = new StringBuilder();
		StringBuilder st=new StringBuilder();
//		String output="";
		for (String word : words) {
			st.append(Character.toUpperCase(word.charAt(0))).append(word.substring(1)).append(" "); 
		}
		System.out.println(st.toString());	
	}

	public static void main(String[] args) {
		int num = 112345211;
		int[] freq = new int[10];
		while (num > 0) {
			freq[num % 10]++;
			num /= 10;
		}
		Math.sqrt(49);
		System.out.println(Math.sqrt(51));
		for (int i = 0; i < 10; i++) 
			if (freq[i] > 0)
				System.out.println(i + ": " + freq[i]);
	}
	
	@Test
	static void squrroot() {
		int value=50;
		double i=0.10001;
		while (i*i<=value) {
			if(i*i==value) {
				System.out.println(i+" is perfect squre of "+value);
				break;
			}
			i++;
		}
	}
	
	@Test
	void SortedOrNoCheak() {
		int arr[]= {2,1,2,3,4,5,6};
		boolean result=true;
		for(int i=0;i<arr.length-1;i++) {
			if(arr[i]>arr[i+1]) {
				result=false;
				break;
			}
		}
		System.out.println(result);
	}
	
	@Test
	void findGCD() {
		int a = 36, b = 60;
		while (b != 0) {
			int temp = b;
			b = a % b;
			a = temp;
		}
		System.out.println("GCD: " + a);
	}
	
	@Test
	static void GCD() {
		int a=36,b=60;
		int result=0;
		for(int i=1;i<a;i++) {
			if(a%i==0&b%i==0) {
				result=i;
				
			}
		}
		System.out.println(result+" is GCD");
	}
	
	static int fact(int n) {
		if(n==0|n==1) {
			return 1;
		}
		return n * (fact(n-1));
	}
	
	@Test
	void factorial() {
		int i=6;
		System.out.println(fact(i));
	}
	
	@Test
	static void RemoveNonAlphanumeric() {
		String input="He@#llo! 123";
		
		input= input.replaceAll("[^a-zA-Z0-9]", "");
		String output=input.replaceAll("^a-zA-Z0-9", "");
		System.out.println(output+"- "+input);
	}
	
	
}
