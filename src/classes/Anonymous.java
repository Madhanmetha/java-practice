package classes;

public class Anonymous {
	void display() {
		System.out.println("apple");
		
	}
	
	public static void main(String[] args) {
//		BLOCK CREATION.(){}
		
		Anonymous obj=new Anonymous(){
			void display() {
				System.out.println("orange");
			}
		};
		
		obj.display();
		
		
		
	}

	
}
