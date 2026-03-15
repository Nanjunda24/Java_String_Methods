package string_methods_practice;

public class StringConcat {
	public static void main(String[] args) {
		
		
		String firstName="Nanjunda";
		String lastName="K M";
		
		System.out.println("Full name: "+firstName+lastName); 
		
		//with + operator
		
		String fullName=firstName+" "+lastName;  //" " used for space between first and last string
		
		System.out.println("Full name: "+fullName);
		
		//Using .concat() method  : only string is allowed for concatenation method
		
		System.out.println(firstName.concat( lastName));  //without space 
		
		System.out.println(firstName.concat( " "+lastName)); //with space 
		
		System.out.println("Nanjunda".concat(" K M"));
		
		
		
		
		
		
		
		
		
		
	}

}
