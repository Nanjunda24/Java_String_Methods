package string_methods_practice;

public class ReverseString {
	public static void main(String[] args) {
		
		String str="Programming";
		
		String empty="";
		
		for(int i=str.length()-1;i>=0;i--){
			
			empty=empty+str.charAt(i);
		}
		
		System.out.println("Reversed string: "+empty);
	}

}
