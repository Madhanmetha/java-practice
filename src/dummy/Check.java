package dummy;
interface A{
	static void display() {
		System.out.println("A");
	}
}
public class Check implements A {
	 //static final int a=11;
	 static void display() {
			System.out.println("B");
	 }
//	 a=20;
	
	public static void main(String[] args) {
		Check aa=new Check();
		aa.display();
		A a1=new Check();
		//a1.display();
		A.display();
				//System.out.println(aa.a);
		
	}

}
