package Logical_Program;

public class PairWithSum {

	public static void main(String[] args) {
		int arr[]= {1,2,3,4,5,6,7};
		
		for(int i=0;i<arr.length;i++) {
			for(int j=i+1;j<arr.length;j++) {				
				if(arr[i]+arr[j]==7) {
					System.out.println(arr[i]+" and "+arr[j]+" is addition is 7");
				}
			}
		}
	}
}
