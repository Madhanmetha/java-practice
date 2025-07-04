package String;
import java.util.*;

public class StringToArray {
	public static void main(String[] args) {
		String name=new String("madhan");
		char arr[]=name.toCharArray();
		for(char c:arr) {
			System.out.println(c);
		}
		System.out.println();
		for(char c:name.toCharArray()) {
			System.out.println(c);
		}
		
		System.out.println();
		for(char c:name.toCharArray()) {
			System.out.println((int)c);
		}
	}
	
	

}
