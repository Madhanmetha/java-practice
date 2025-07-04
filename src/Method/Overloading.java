package Method;

import Constructor.Rectangle;

public class Overloading {
	int d;
	float f;
	String name;
	
	String add(String name) {
		this.name=name;
		return name;
	}
	
	void add(int d,float f) {
		this.d=d;
		this.f=f;
	}


void display(){
		
		System.out.println(d+" "+f);

	}
	
	public static void main(String[] args) {

		Overloading r1=new Overloading();
		System.out.println(r1.add("apple"));
		r1.add(6,1.00f);
		r1.display();



		
	}
}
