package Logical_Program;

import org.testng.annotations.Test;

public class ReverseWordsInSentence {

	public static void main(String[] args) {
		String input="Hello word";
		
		String []input1=input.split(" ");
		String output="";
		for(String val:input1) {
			for(int i=val.length()-1;i>=0;i--) {
				output+=val.charAt(i);
			}
			output+=" ";
		}
		System.out.println(output);
		
	}
	@Test
	static void m1() {
		int arr[]= {1,2,3,0,5,7,0,9};
		for(int i=0;i<arr.length;i++) {
			for(int j=0;j<arr.length-1;j++) {
				if(arr[j]>arr[j+1]) {
					int temp=arr[j];
					arr[j]=arr[j+1];
					arr[j+1]=temp;
				}
			}
		}
		for(int a:arr) {
			System.out.print(a+", ");
		}
	}
}
