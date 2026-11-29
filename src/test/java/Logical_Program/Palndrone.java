package Logical_Program;

import java.util.HashMap;

public class Palndrone {

	public static void main(String[] args) {  
		charCount();
		chartono();
		String input = "madam";    
		input=reverseString();
		System.out.println(input);
		String reversed = new StringBuilder(input).reverse().toString();         
		System.out.println("Is palindrome: " + input.equals(reversed));     
	} 
	
	
	static void palindrome() {
		String input="MADAM";
		int i=0;
		int end=input.length()-1;
		String output="";
		
		for(i=end;i>=0;i--) {
			output+=input.charAt(i);
		}
		if(input.equals(output)) {
			System.out.println(input+" - is palindrome");
		}else {
			System.out.println(input+" - is not palindrome");
		}
	}
	
	public static void charCount(){
		String input="abbaccbdadf";
		HashMap<Character,Integer> map=new HashMap<Character,Integer>();
		for(int i=0;i<input.length();i++) {			
			char val1=input.charAt(i);			
			map.put(val1,map.getOrDefault(val1, 0)+1);
		}
		String output="";
		for(char c:map.keySet()) {
			int a=map.get(c);
			for(int i=0;i<a;i++) {
				output+=c;
			}
		}
		System.out.println(output);
		
		System.out.println(map);		
	}
	
//	input=aaabbcccc Output=a3b2c4;
	static void chartono() {
		String input="aaabbcccc";
		HashMap<Character,Integer> map=new HashMap<Character,Integer>();
		for(char c:input.toCharArray()) {
			map.put(c, map.getOrDefault(c, 0)+1);
		}
		String output="";
		for(char c:map.keySet()) {
			output+=c+""+map.get(c);						
		}
		System.out.println("Final output is - "+output);
	}
	
	static String reverseString() {
		String input ="MADAM";
		String output="";
		for(int i=input.length()-1;i>=0;i--) {
			output+=input.charAt(i);
		}
		return output;
	}
	
	
}
