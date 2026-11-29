package Logical_Program;

public class BinaryGap {
	public static int binaryGap(long n) {
        int maxGap = 0;
        int currentGap = 0;
        boolean seenOne = false;

        while (n > 0) {
            if ((n & 1) == 1) {
                if (seenOne) {
                    maxGap = Math.max(maxGap, currentGap);
                }
                seenOne = true;
                currentGap = 0;
            } else if (seenOne) {
                currentGap++;
            }
            n >>= 1;
        }

        return maxGap;
    }
	
	 public static void main(String[] args) {
	        long n = 1101001000111101l;
	        System.out.println("Binary Gap: " + binaryGap(n));
	 }
}
