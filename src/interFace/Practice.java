package interFace;

interface A {
	default void greet() {
		System.out.println("Hello from A");
	}
}
interface B extends A{
	void greet() ;
}
public class Practice implements B{
	public void greet() {
		System.out.println("Hello from Test");
		A.super.greet();
//		because it is abstractmethod
	}
	public static void main(String[] args) {
		Practice p1= new Practice();
		p1.greet();
		
	}
}