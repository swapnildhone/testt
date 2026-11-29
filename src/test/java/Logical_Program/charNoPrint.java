package Logical_Program;

import java.util.*;

public class charNoPrint {

	public static void main(String[] args) {
		generate_full_value();
		generate_full_Count_value();
	}

	public static void generate_full_value() {
		String input = "a1b2c3";
		for(int i=0;i<input.length();i+=2) {
			char ch=input.charAt(i);
			int count=input.charAt(i+1)-'0';
			for(int j=0;j<count;j++) {
				System.out.print(ch);
			}
		}
	}
	
	public static void generate_full_Count_value() {
		String input = "aabbbcccc";
		char[]chararr=input.toCharArray();
		String output="";
		HashMap <Character,Integer> map=new HashMap <Character,Integer>();
		for(char ch:chararr) {
			map.put(ch, map.getOrDefault(ch, 0)+1);
		}
		System.out.println(map);
		for(char ch:map.keySet()) {
			output+=ch+""+map.get(ch);
		}
		System.out.println(output);
	}
	
}


