package Logical_Program;

import java.util.*;

import org.testng.annotations.Test;

public class RotateArray {

	public static void main(String[] args) {
		int[] arr = {1,2,3,4,5,6};
		int k = 2;
		int n = arr.length;
		k = k % n;
		reverse(arr, 0, n - 1);
		reverse(arr, 0, k - 1);
		reverse(arr, k, n - 1);
		for (int num : arr) 
			System.out.print(num + " ");
	}
	static void reverse(int[] arr, int start, int end) {
		while (start < end) {
			int temp = arr[start];
			arr[start++] = arr[end];
			arr[end--] = temp;
		}
	}
	
	@Test
	static void arrayroatate() {
		int[] arr = {1,2,3,4,5,6,3};		
		int start=0,end=arr.length-1;		
		while(start<end) {
			int temp=arr[start];
			arr[start]=arr[end];
			arr[end]=temp;
			start++;end--;
		}
		for(int a:arr) {
			System.out.print(a+", ");
		}
		System.out.println();
	}
	
	@Test
	static void commonValue() {
		int[] a = {1, 2, 3, 4}, b = {3, 4, 5, 6};

		Set<Integer> set= new HashSet<Integer>();
		for(int aa:a) {
			set.add(aa);
		}
		for(int aa:b) {
			if(set.contains(aa)) {
				System.out.println(aa+" is present in previous array");
			}
		}
	}
	
	@Test
	static void main11() {
		String sentence = "Hello from the other side";
		String[] words = sentence.trim().split(" ");
		System.out.println("Word count: " + words.length);
	}
	
	@Test
	static void countNo() {
		int num = 112345211;
		int add=0;
		ArrayList<Integer> set =new ArrayList<Integer>();
		while(num>0) {
			set.add( num % 10);
			num = num/10;
		}
		for(int a:set) {
			add+=a;
		}
		System.out.println(add);
	}

}
