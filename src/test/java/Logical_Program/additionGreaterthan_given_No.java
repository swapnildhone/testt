package Logical_Program;

public class additionGreaterthan_given_No {

	public static void main(String[] args) {
//		addition();
		returnArryrevrse();
		
//		int arr[]= {1101,111,1123,1232,424452,2332};
//		for(int no:arr) {
//			int givenNo=no;
//			int add=0;
//			while(no>0) {
//				int c=no%10;
//				no=no/10;
//				add+=c;
//			}
//			if(add>3) {
//				System.out.println(givenNo+" is addition greater than 3");
//			}
//		}
	}
	
	public static void addition() {
		int [] arr={111,222,11101,1100,0111};
		for(int val:arr) {
			int orgval=val;
			int add=0;
			while(val>0) {
				add+=val%10;
				val=val/10;
			}
			if(add>=3) {
				System.out.println(orgval+" addition is greater than 3");
				break;
			}
		}
	}

	
	public static void returnArryrevrse() {
		int [] arr={5555,222,11101,1100,11121};
		int i=0;
		for(int no:arr) {
			int reverse=0;
			
			while (no>0) {
				int temp=no%10;
				no=no/10;
				reverse=reverse*10+temp;
			}
			System.out.println(reverse);
			arr[i]=reverse;
			i++;
		}
		for(int no:arr) {
			System.out.println(no);
		}
		System.out.println(01111);
	}
}
