package oops;

abstract class Car{
	Car(){
		
			System.out.println("no abstract method");
	}
	
	String name;
	
	abstract void Greeting();
	void Test() {
		System.out.println("Abstract");
	}
}

class Bmw extends Car{
	
	Bmw(){
		
		System.out.println("no abstract method");
	}

	public void Greeting() {
		System.out.println("welcome");
	}
	
	void Model() {
		System.out.println("BMW M series");
	}
	
}
public class Abstraction {

	public static void main(String[] args) {
		
//		Car c=new Bmw();
//		c.Greeting();
		
		Bmw b=new Bmw();
		b.Test();

		b.Model();
		
		b.Greeting();

		
	}

}
