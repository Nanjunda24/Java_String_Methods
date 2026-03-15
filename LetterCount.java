package string_methods_practice;
import java.util.Scanner;

public class LetterCount {
	public static void main(String[] args) {
			
	        Scanner sc = new Scanner(System.in);

	        // Input string
	        System.out.print("Enter a string: ");
	        String str = sc.nextLine();

	        // Convert to lowercase for uniform counting
	        str = str.toLowerCase();

	        // Array to store frequency of letters a–z
	        int[] freq = new int[26];

	        // Count frequency of each letter
	        for (int i = 0; i < str.length(); i++) {
	            char ch = str.charAt(i);
	            if (ch >= 'a' && ch <= 'z') { // only letters
	                freq[ch - 'a']++;
	            }
	        }

	        // Display frequencies
	        System.out.println("\nLetter Frequencies:");
	        for (int i = 0; i < 26; i++) {
	            if (freq[i] > 0) {
	                System.out.println((char) (i + 'a') + " : " + freq[i]);
	            }
	        }

	        sc.close();
	    }
	}


