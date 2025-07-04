package oops;

//Hear the parent class one has the child class called two Parent class one have a method called one
//Class have two method, One static, another is instance 
//Static method can be called without creating the object

class One{
	
	void one() {
		System.out.println("Method inside the parent class");
	}
	
	class Two{
		static void two() {
			System.out.println("Without using object");
		}
		
		void two(int a) {
			System.out.println(a+" using object");
		}
		
		
	}
}

public class NestedClass {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
//		if the method is static no need to create the object because the static allocates the memory first itself
		One.Two.two();
		
//		Are not using the static to create the method we should create a object to access it
		One ob=new One();
		ob.one();
		
//		To create the object for the child class inside a parent class
		One.Two ob2=ob.new Two();
		ob2.two(6);
		
		
	}

}
