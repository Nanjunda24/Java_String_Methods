package string_methods_practice;

public class CountVowelsAndAConsonant {
	    public static void main(String[] args) {
	        String str = "Programming is fun"; // You can change the input string here
	        str = str.toLowerCase(); // Convert to lowercase to make comparison easier

	        int vowels = 0, consonants = 0;

	        for (int i = 0; i < str.length(); i++) {
	            char ch = str.charAt(i);

	            if ((ch >= 'a' && ch <= 'z')) { // Only process alphabets
	                if (ch == 'a' || ch == 'e' || ch == 'i' || ch == 'o' || ch == 'u') {
	                    vowels++;
	                } else {
	                    consonants++;
	                }
	            }
	        }

	        System.out.println("Vowels: " + vowels);
	        System.out.println("Consonants: " + consonants);
	    }
	}



