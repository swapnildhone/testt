package Logical_Program;

import java.util.Arrays;

public class revrseString {
	public static void main(String[] args) {
		int [] a= {1,3124,2442,3124,14142,2344};
		reverse(a);
		String [] arr= {"Swapnil","Dhone","Sagar"};
		reverseString(arr);
//		StringBuliderReverseString();	
//        String a= "Selenium";
//        String b="";
//        
//
//        int size=a.length()-1;
//        for(int i=size;i>=0;i--){
//            b=b+a.charAt(i);
////            System.out.print(a.charAt(i));
//                
//        }
//       System.out.println(b);
	}
	
	public static void StringBuliderReverseString() {
		String abc="HelloSwapnil";
		
		StringBuilder rev=new StringBuilder(abc).reverse();
		System.out.println(rev);
	}
	
	public static void reverse(int[] arr) {
		pri(arr);
	    int left = 0, right = arr.length - 1;

	    while (left < right) {
	        int temp = arr[left];
	        arr[left] = arr[right];
	        arr[right] = temp;
	        left++;
	        right--;
	    }
	    System.out.println();
	    pri(arr);
	}

	public static void pri(int [] arr) {
		for(int i:arr) {
			System.out.print(i+", ");
		}
	}
	public static void priString(String [] arr) {
		for(String i:arr) {
			System.out.print(i+", ");
		}
	}
	
	public static void reverseString(String[] arr) {
		priString(arr);
	    int left = 0, right = arr.length - 1;

	    while (left < right) {
	    	String temp = arr[left];
	        arr[left] = arr[right];
	        arr[right] = temp;
	        left++;
	        right--;
	    }
	    System.out.println();
	    priString(arr);	 
	    int i=0;
	    for(String a:arr) {
	    	arr[i]=reverseWord(a);
	    	i++;
	    }
	    System.out.println();
	    priString(arr);	 
	}
	
	static String reverseWord(String word) {
		String[] carr = word.split("");	    	 
		int cleft=0,cright=carr.length-1;
		while(cleft<cright) {
			String temp=carr[cleft];
			carr[cleft]=carr[cright];
			carr[cright]=temp;
			cleft++;
			cright--;
		}
		return Arrays.toString(carr).replace(", ", "").replace("[", "").replace("]", "");

	}
}
