package String;

public class stringBasic {

	public static void main(String[] args) {
		
		String str="Madhan";
//BOTH STR & STR1 ARE STRING LITERALS STORES IN THE STRING CONSTANT POOLS
// IT WILL ALSO HAVE IT IN THE SAME OBJECT
		String str1="Madhan";
		System.out.println(str);
		
//ANOTHER METHOD USING CONSTRUCTOR
		String str2=new String("Madhan");
		String str3=new String("MAdhan");

		
//IT WILL STORE IN DIFF OBJECT 
//IT WILL BE STORED IN THE HEEP MEMORY
		System.out.println(str1);
//DOUBLE EQUAL WILL ONLY CHECK REFERENCE NOT THE STRING
//BOTH THE STR AND STR1 IS IN SAME OBJECT IN THE STRING LITERALS
		System.out.println(str==str1);
//STR AND STR2 DIFF OBJECT
		System.out.println(str==str2);
		System.out.println(str.equals(str2));
		System.out.println("diff "+str.equalsIgnoreCase(str3));
		System.out.println(str.length());
		System.out.println(str.concat(" metha"));
		
		
	}

} 
