package Method;

class Parent{
		
	
	
	static void print(Parent objName) {
		System.out.println("aaa");
	}

	 void ans(){
		print(this);
	}
	
}

public class ObjPassingAsAParameter {
	public static void main(String[] args) {
		
		Parent p=new Parent();
		p.ans();
	}
	

	
	
}
