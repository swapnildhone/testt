package Logical_Program;

import java.util.*;
import org.testng.annotations.Test;

public class FactorialRecursion {

	public static void main(String[] args) {
		first_non_repeting_value();
		countDuplicate();
		sortList();
		int n = 4;
		SortList();
		System.out.println("Factorial: " + fact(n));
	}
	
	static int factorial(int n) {
		if(n==0|n==1) {
			return 1;
		}
		return n * factorial(n - 1);
	}
	
	public static int fact(int no) {
		if(no==0|no==1) {
			return 1;
		}
		return no*fact(no-1);
	}

	
	public static void SortList() {
		List<Integer> list = Arrays.asList(5, 3, 8, 1);
		Collections.sort(list);
		System.out.println(list);
	}
	
	static void sortList() {
		int [] arr= {1,2,432,654,3452,34234,5452,22,214,435};
		for(int i=0;i<arr.length;i++) {
			for(int j=0;j<arr.length-1;j++) {				
				if(arr[j]>arr[j+1]) {					
					int temp=arr[j];
					arr[j]=arr[j+1];
					arr[j+1]=temp  ;
				}				
			}
		}
		System.out.println("Sort arry");
		for(int no:arr) {
			System.out.print(no+", ");
		}
		System.out.println();
	}
	
	@Test
	static void countDuplicate() {
		int arr[]= {1,2,312,34,21,12,31,1,13,34,2,34,21};
		HashMap<Integer,Integer> map=new HashMap<Integer,Integer>();
		for(int no:arr) {			
			map.put(no, map.getOrDefault(no, 0)+1 );
//			map.put(ch, map.getOrDefault(ch, 0)+1);
//			System.out.println(map.getOrDefault(no, map.get(no)) );
		}
		System.out.println(map);		
	}
	
	
	static void first_non_repeting_value() {
		int arr[]= {1,2,312,34,21,12,31,1,13,34,2,34,21};
		HashMap<Integer,Integer> map=new HashMap<Integer,Integer>();
		for(int no:arr) {
			map.put(no, map.getOrDefault(no,0)+1);
		}
		for(int a:map.keySet()) {
			if(map.get(a)==1) {
				System.out.println(a+" is first non repating");break;
				
			};
		}
	}
	

}
