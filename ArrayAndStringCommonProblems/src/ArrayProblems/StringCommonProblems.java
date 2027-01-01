package ArrayProblems;

public class StringCommonProblems {

	/**
	 * 0.reverse string
	 * 1.counting duplicate characters
	 * 2.find first non-repeated character
	 * 3.reverse letters and words
	 * 4.count vowels and consonants
	 * 5.count occurrence of a character
	 * 6.remove whitespace from a string
	 * 7.check if string is a palindrome
	 * 8.remove duplicate characters
	 * 9.remove given character
	 * 10.find character with most occurrence
	 * 11.sort string array by length
	 * 12.check if string contains substring
	 * 13.count substring occurrences in a string
	 * 14.check if two strings are anagrams
	 * 15.find longest common prefix
	 * 16.find anagrams in a string
	 * 17.find first duplicate character
	 * 18.find duplicate chars
	 * 19.return index of first unique character
	 * */
	
	//0.reverse string
	public static String reverseString(String str) {
		int p1 = 0;
		int p2 = str.length()-1;
		char[] arr = str.toCharArray();
		while(p1 < p2) {
			char temp = arr[p1];
			arr[p1] = arr[p2];
			arr[p2] = temp;
			p1++;
			p2--;
		}
		return new String(arr);
	}
	
	// reverse string
	public static String reverseStringAux(String str) {
		char[] c = str.toCharArray();
		for(int i=0; i<c.length/2; i++) {
			char temp = c[i];
			c[i] = c[c.length-1];
			c[c.length-1] = temp;
		}
		return new String(c);
	}
	
	public static void main(String[] args) {
		System.out.println(reverseString("hello"));
	}
}
