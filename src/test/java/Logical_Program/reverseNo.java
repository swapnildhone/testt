package Logical_Program;

public class reverseNo {



	public static void main(String[] args) {
		MaxNoinArr();
		int[] arr = {10, 25, 7, 42, 18};
		int max = Integer.MIN_VALUE;
		for (int num : arr) {
			if (num > max) {
				max = num ;
			}
		}
		System.out.println("Highest integer: " + max);		
	}
	
	public static void MaxNoinArr() {
		int []arr= {112,3432,234,423,324,423,23131};
		int min=0;
		
		for(int num:arr) {
			if(num>min) {
				min=num;
			}
			
		}
		System.out.println(min);
	}



}
