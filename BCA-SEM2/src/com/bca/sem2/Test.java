package com.bca.sem2;

public class Test {

	
	// binary to decimal
	public static double binaryToDecimal(int[] code, int base) {
		double sum = 0;
		int k = 0;
		for(int i=code.length-1; i>=0; i--) {
			if(code[i] == 1) {
				double place = Math.pow(base, k);
				sum += place * code[i];
			}
			k++;
		}
		return sum;
	}
	
	public static void main(String[] args) {
		int[] b1 = {1,1,0,0,1,0};
		System.out.println(binaryToDecimal(b1, 2));
	}

}
