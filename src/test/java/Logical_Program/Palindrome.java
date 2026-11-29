package Logical_Program;

public class Palindrome {
	
	public static void main(String[] args) {
		testpalin();
	}
	
	public static void testpalin() {
		String val="maddam";
		boolean result=true;
		
		for(int i=0;i<val.length();i++) {
			
			if(val.charAt(i)!=val.charAt((val.length()-1)-i)) {
				result=false;
				break;
			}
		}
		
		if(result) {
			System.out.println("palindrone");
		}else {
			System.out.println("Not palindrone");
		}
	}

}
