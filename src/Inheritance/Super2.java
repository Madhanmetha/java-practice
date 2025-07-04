package Inheritance;
import java.util.*;


class appa{
	String[] name;
	int a;
	appa(String[] name,int a){
		this.a=a;
		this.name=name;
	}
	void k() {
		System.out.println("gokul");
	}
	
}

class son extends appa{
	son(String[] name,int a){
		
		super(name,a);
	}
	void display() {
		System.out.println(Arrays.toString(name));
		System.out.println(a);
		super.k();

	}
}

public class Super2 {

	public static void main(String[] args) {
		String[] name= {"madhan","sharmila"};
		int a=10;
		son aa=new son(name,a);
		aa.display();
	}

}
