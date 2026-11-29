package Logical_Program;

public class SplitWorld {
	public static void main(String[] args) {

		alternateway();

		String str = "selenium1234";
		String word = str.replaceAll("[0-9]", "");
		String number = str.replaceAll("[^0-9]", "");

		System.out.println("Word: " + word);
		System.out.println("Number: " + number);
	}


	public static void alternateway() {
		String str = "selenium1234";

		StringBuilder word = new StringBuilder();
		StringBuilder number = new StringBuilder();

		for (char ch : str.toCharArray()) {

			if (Character.isLetter(ch)) {
				word.append(ch);
			} else if (Character.isDigit(ch)) {
				number.append(ch);
			}
		}

		System.out.println("Word: " + word);
		System.out.println("Number: " + number);
	}
}
