package Method;
import java.util.Scanner;
public class ArithmaticOperation {
	
	
	int add(int a,int b) {
		
		return a+b;
	}
	
	int sub() {
		
		int a=10;
		int b=12;
		
		return a-b; 
	}
	
	void multi(int a,int b) {
		 
		
		System.out.println(a*b); 
		
	}
	
	void divide() {
		int a=100;
		int b=12;
		
		System.out.println(a/b);
		
	}



	public static void main(String[] args) {
		
		
		
		ArithmaticOperation obj=new ArithmaticOperation();
		
		System.out.println(obj.add(12, 13));
		obj.multi(100,10); 
		obj.divide();
		obj.sub(); 
		
					
	}

}

//public static void withReturn(int a,int b) {
//	int c=a+b;
//}
