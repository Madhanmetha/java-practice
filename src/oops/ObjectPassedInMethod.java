package oops;

class Value{
	String name;
	int price;
	
	Value(){
		this.name="apple";
		this.price=100000;
	}
	
	Value(String name,int price){
		this.name=name;
		this.price=price;
	}
	
	void test(Value obj1) {
		this.name=obj1.name;
		
	}
	
	void display() {
		System.out.println(name+" is "+price);
	}
	
//	Without parameter with written type
	
	Value get() {
		Value a=new Value();
		a.name="oppo";
		a.price=500;
		return a;
		
	}
	
}

class Value2{
	String name;
	int price;
	
	Value2 get2(String name,int price) {
		Value2 b=new Value2();
		b.name=name;
		b.price=price;
		return b;
		
	}
		
	void display() {
		System.out.println(name+" is "+price);
	}
		
}


public class ObjectPassedInMethod {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Value obj=new Value();
		obj.display();
		
		Value obj1=new Value("orange",3);
		obj1.display();
		
		Value obj2=new Value();
		obj2.test(obj1);
		obj2.display();
		
		Value obj3=obj1.get();
		obj3.display();
		
		
		
		
//		other class
		
		Value2 obj4=new Value2();
		
		Value2 obj5=obj4.get2("madhan",12);
		obj5.display();



	}

}
