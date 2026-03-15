package string_methods_practice;

public class RemovingDuplicateString {
	public static void main(String[] args) {
		
	
	
	String str="Programming";
	
	String empty="";
	
	for(int i=0;i<str.length();i++) {
		
		char ch=str.charAt(i);
		
		String c=String.valueOf(ch);
		
		if(!(empty.contains(c))){
			
			empty=empty+c;
			
		}
	} 
	System.out.println("Reversed string is: "+empty);
   }

}
