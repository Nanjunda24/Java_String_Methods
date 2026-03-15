package string_methods_practice;

public class StrMethods {
	public static void main(String[] args) {
		
		String s1 ="Java";
		String s2 ="java";
		
		String s=new String("Java");
		String s3=new String("Java");
		
		
		
		System.out.println("Lenagth of the string : "+s1.length());
		System.out.println(s1.equals(s2));
		System.out.println(s1.equalsIgnoreCase(s2));
		
		System.out.println("Comparing Address with new keyword: " +(s==s1));
		
		
	}

}
