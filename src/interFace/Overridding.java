package interFace;

interface a{
	default void run() {
		System.out.println("a");
	}
}
class b implements a{
	public void run() {
		System.out.println("b");

	}
}
public class Overridding {
	public static void main(String[] args) {
		b b1=new b();
		a a1=new b();
		b1.run();
		a1.run();
		
	}

}
