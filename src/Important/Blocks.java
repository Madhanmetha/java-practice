package Important;

public class Blocks {
	
	static {
		System.out.println("This is Static Block");
	}
	
//	EMPTY BLOCK OR INSTANCE BLOCK
	{
		System.out.println("This is Empty Block");
	}
	
//	CONSTRUCTOR
	
	Blocks(){
		System.out.println("Constructor");
	}

	public static void main(String[] args) {
		System.out.println("THis is a Main Method");
		
		Blocks b=new Blocks();
		
	}

}
