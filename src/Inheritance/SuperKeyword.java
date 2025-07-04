package Inheritance;

class A{
	String name;
	int mark;
	
	A(String name,int mark){
		this.name=name;
		this.mark=mark;
		System.out.println("m");

	}
	void display() {
		System.out.println(mark+" "+name);
	}
	
}

class B extends A{
	B(String name,int mark){
		super(name,mark);
		System.out.println("k");
	}

}

class C extends B{
	C(String name,int mark){
		super(name,mark);
		System.out.println("h");

	}

}


public class SuperKeyword {

	public static void main(String[] args) {
//		A obj=new A("madhan",10);
		B obj1=new B("KAVYA",45);
//		C obj2=new C("harish",45);


		obj1.display();
	}

}
