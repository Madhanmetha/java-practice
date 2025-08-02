package classes;

public class Static {
	static class Nested{
		void display() {
			System.out.println("abcd");
		}
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Nested nest=new Nested();
		nest.display();
	}

}
