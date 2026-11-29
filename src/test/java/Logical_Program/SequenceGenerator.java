package Logical_Program;

 import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public class SequenceGenerator {
    public static List<Integer> generateSequence(int start, int step) {
    	  List<Integer> sequence = new ArrayList<>();

          int high = start;
          int low = step;

          sequence.add(high);
          sequence.add(low);

          while (high - step > low + step) {
              high -= step;
              low += step;

              sequence.add(high);
              sequence.add(low);
          }

          return sequence;
    }

    public static void main(String[] args) {
    	countChar();
//        System.out.println(pseq(100, 10));
        // [100, 10, 90, 20, 80, 30]
    }
    
    static ArrayList<Integer> pseq(int start,int step) {
    	ArrayList<Integer> sq=new ArrayList<>();
    	int high = start;
        int low = step;
    	sq.add(start);
    	sq.add(step);
    	
    	while(start-low>low+step) {
    		high-=step;
    		low+=step;
    		sq.add(high);
    		sq.add(low);
    	}
    	return sq;
    }
    
    static void countChar() {
    	String val="String";    	
    	String []str=val.split("");    	
    	HashMap<String,Integer> map=new HashMap<String,Integer>();
    	
    	for(String s:str) {
    			map.put(s,map.getOrDefault(s, 0)+1);    			
    	}
    	System.out.println(map);
    	
    }

}
