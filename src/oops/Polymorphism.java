package oops;

class Overloading{
	void greetings() {
		System.out.println("morning");
	}
	
	void greetings(int a) {
		System.out.println(a);
	}
	
}

class Overriding{
	void greetings() {
		System.out.println("hello");
	}
}

class Overriding2 extends Overriding{
	void greetings() {
		System.out.println("hi");
	}
}


public class Polymorphism {

	public static void main(String[] args) {
		Overloading t1=new Overloading();
		Overriding t2=new Overriding();
		Overriding2 t3=new Overriding2();

		
		t3.greetings();
		

		
		
	}

}
