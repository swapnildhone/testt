package Logical_Program;
import java.util.*;

import org.testng.annotations.Test;
public class FindMissingNumber {
	
	public static void main(String[] args) {
//		What is the output of this Java code?
				int a = 10;
				System.out.println(a++ + ++a);
		firstmissingNo();
		int[] arr = {1, 2, 4, 5, 6};
		int n = 6;
		int sum = n * (n + 1) / 2;
		for (int num : arr) {
			sum -= num;
		}
		System.out.println("Missing number: " + sum);
	}
	
	@Test
	static void missingNo() {
		int[] arr = {1, 2, 4, 5, 6};
		int no=6;
		
		int sum=no *(no+1)/2;
		
		for(int i:arr) {
			sum-=i;
		}
		System.out.println(sum + " is Missing no");
	}
	
	static void firstmissingNo() {
		int arr[]= {1,2,3,4,9};
		
		Set<Integer> set=new HashSet<Integer>();
		
		for(int n:arr) {
			if(n>0) {
				set.add(n);
			}
		}
		int i=2;
		while(set.contains(i)) {
			i++;
		}
		
		System.out.println("First missing no - "+i);
	}

	

}
//42/2=21