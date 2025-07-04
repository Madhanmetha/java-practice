package Inheritance;

class Saravanan {
	int a=9;
	void Property(int a) {
		this.a=a;
		System.out.println(a+1);
	}
}

class Madhan extends Saravanan{
	void Property(int a) {
		this.a=a;
		System.out.println(a);
	}
}
public class SingleInheritance {

	public static void main(String[] args) {
		Saravanan obj=new Madhan();
		obj.Property(11);
	}

}