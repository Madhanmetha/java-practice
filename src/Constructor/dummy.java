package Constructor;

public class dummy {

	dummy() {
		System.out.println("one");
	}
	
	dummy(int a){
		System.out.println("two");

	}
	
	dummy(int a,int b){
		System.out.println("three");

	}

	public static void main(String[] args) {
		dummy d1=new dummy();
		dummy d2=new dummy(2);

		

	}

}
