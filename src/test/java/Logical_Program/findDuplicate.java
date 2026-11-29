package Logical_Program;

import java.util.*;

import org.testng.annotations.Test;

public class findDuplicate {
	public static void main(String[] args) {
		int a = 10;
		int b = 3;
		System.out.println(a % b);
		Remove_duplicate_characters_from_a_string();
		findDuplicateNo();
		
	}
	
	static void findDuplicateNo() {
		int [] arr= {111,223,123,2312,111,223};	
//		Set<Integer> set=new HashSet<Integer>();
		ArrayList<Integer> set=new ArrayList<Integer>();
		for(int no:arr) {
			if(!set.contains(no)) {
				set.add(no);
			}else {
				System.out.println(no+" is duplicate");
			}
		}
		System.out.println("After duplicate Delete - "+set);
	}
	
	
	static void  Count_frequency_of_each_character_in_string() {
		
	}
	
	static void Remove_duplicate_characters_from_a_string() {
		String input="aaabbcc";
		String output="";
		Set <Character> ch=new HashSet<Character>();
		for(char c:input.toCharArray()) {
			if(!ch.contains(c)) {
				ch.add(c);
				output+=c;
			}
		}
		System.out.println(output);
	}
	
	@Test
	static void m1() {
		String input="Swapanil";
		List set =new ArrayList<Character>();
//		Find first repeting char
		for(char c:input.toCharArray()) {
			if(set.contains(c)) {
				System.out.println(c+" - this is first duplicate");
			}else {
				set.add(c);
			}
		}
		System.out.println(set);
		
	}
	

}
