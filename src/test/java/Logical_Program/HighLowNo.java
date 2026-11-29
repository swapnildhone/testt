package Logical_Program;

import java.util.Arrays;

public class HighLowNo {

	public static void main(String[] args) {
		int []arr= {112,3432,234,423,324,423,23131};
		maxno(arr);
//		MaxNoinArr(arr);
//		v1();
	}
	
	public static void maxno(int []arr) {
		
		System.out.println(arr);
	}

	public static void MaxNoinArr(int []arr) {
		
		int min=0;
		for(int i:arr) {
			System.out.println(i);
		}

		//		Object sortedarr = arr.sort();

		Arrays.sort(arr);
		System.out.println("--------------------");

		for(int i:arr) {
			System.out.println(i);
		}

		//		 System.out.println(arr);

		for(int num:arr) {
			if(num>min) {
				min=num;
			}
		}
		System.out.println(min);
	}

	public static void v1() {
		int num = 5, factorial = 2;
		for (int i = 1; i <= num; i++) {
			factorial *= i;
		}
		System.out.println(factorial);
	}

}
