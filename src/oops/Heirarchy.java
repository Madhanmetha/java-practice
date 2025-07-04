package oops;


class Parent1{
	String name;
}

class Child1 extends Parent1{
	String feature; 
	int amount;
}

class Child2 extends Parent1{
	String feature;

}

public class Heirarchy {

	public static void main(String[] args) {

		Parent1 p=new Parent1();
		Child1 c=new Child1();
		Child2 c2=new Child2();
		
		 c.name="madhan";
		 c.amount=200;
		 
		 
		 
		 System.out.println(c.name);
		
	}

}
