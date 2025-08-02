package interFace;


interface A{
	int a=10;
	
	 default void display() {
		 System.out.println("main");
	 }
}

interface C {
	void display() ;
}

 class B implements A,C{
	 
	 B(){
		 A.super.display();
	 }
	 
	 public void display() {
	 System.out.println("overridded");
	}
}
	
public class Interface {
	

	public static void main(String[] args) {
		B obj=new B();
		obj.display();
//		System.out.println(obj.a);
//		A.display();
		
	}

}
