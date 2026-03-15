package string_methods_practice;
import java.util.Arrays;

public class AnagramCheck {
	

	    public static void main(String[] args) {
	        String str1 = "Listen";
	        String str2 = "Silent";

	        // Convert both strings to lowercase to make it case-insensitive
	        str1 = str1.toLowerCase();
	        str2 = str2.toLowerCase();

	        // Check if lengths are equal
	        if (str1.length() != str2.length()) {
	            System.out.println("Not Anagrams");
	        } else {
	            // Convert strings to char arrays
	            char[] arr1 = str1.toCharArray();
	            char[] arr2 = str2.toCharArray();

	            // Sort both arrays
	            Arrays.sort(arr1);
	            Arrays.sort(arr2);

	            // Compare sorted arrays
	            if (Arrays.equals(arr1, arr2)) {
	                System.out.println("The strings are Anagrams");
	            } else {
	                System.out.println("Not Anagrams");
	            }
	        }
	    }
	}

