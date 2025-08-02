package classes;

public class NonStatic {
	class Nested{
		void display() {
			System.out.println("abcd");
		}
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		NonStatic obj=new NonStatic();
		Nested nest=obj.new Nested();
		nest.display();
	}

}
