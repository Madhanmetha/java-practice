package oops;

class Gparent{
	String name;

}

class Parent extends Gparent{
	String feature;
}

class Child extends Parent{
	String feature;
}


public class MultiLevel {

	public static void main(String[] args) {
		
		MultiLevel b=new MultiLevel();
		Gparent g=new Gparent();
		Parent p=new Parent();
		Child c=new Child();
		
		g.name="thatha";
		p.name="appa";
		c.name="magan";
		
		System.out.println(g.name);
		System.out.println(p.name);
		System.out.println(c.name);

		

	}

}
