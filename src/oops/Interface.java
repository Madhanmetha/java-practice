package oops;

interface Truck{	
	static String name ="d";
	abstract void Greeting();
	void msg();
	static void test() {
		System.out.println("hi");
	}
}
 
interface Jeep{
	void wheels();
}

class B implements Truck,Jeep{
	public void Greeting() {
		System.out.println("welcome");
	}
	
	public void msg() {
		System.out.println("good Morning");
	}
	
	public void wheels() {
		System.out.println("5 wheels");
	}

}

public class Interface {

	public static void main(String[] args) {
		
		B t=new B();
		B j=new B();
		
		System.out.println(Truck.name);
		
		t.msg();
		j.wheels();

		


	}

}
