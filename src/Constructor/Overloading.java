package Constructor;


class a{
	void display(){
		System.out.println("Super constructor");
	}
}

class b extends a{
	
	void display(){
		super.display();
		System.out.println("sub constructor");
	}
}
public class Overloading {
	

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
//		b obj=new b();
//		obj.display();
		
		a obj1=new b();
		obj1.display();
		
//		new b();
		
	}

}
