package Logical_Program;

import java.util.*;
import java.util.function.Function;

public class SameValueseprate_Array {
	
	public static void main(String[] args) {
		 String[] arr = {"eat", "tea", "tan","ate", "nat", "bat"};

		 String str = "123.30";

		 double d = Double.parseDouble(str);

		 int num = (int) d;

		 System.out.println(num+" "+d );
		 
		 Map<String,ArrayList<String>> map=new LinkedHashMap<>();
		 
		 for(String val:arr) {
			 char []ch=val.toCharArray();
			 
			 Arrays.sort(ch);
			 
			 String key=new String(ch);
			 map.computeIfAbsent(key, new Function<String, ArrayList<String>>() {
				@Override
				public ArrayList<String> apply(String k) {
					return new ArrayList<>();
				}
			}).add(val);
			 
		 }
		 System.out.println(new ArrayList<>(map.values()));
	}
	
	

}
