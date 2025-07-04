package Inheritance;

class GrandParent{
	String name;
	GrandParent(String name){
		this.name=name;
		this.show();
	}
	void show() {
		System.out.println("name = "+name);	
	}	
}
class Parent extends GrandParent{
	int age;
	Parent(String name,int age){
		super("saravanan");
		this.name=name;
		this.age=age;
		this.show();
	}
	void show() {
		System.out.println("name = "+name+"age = "+age);	
	}
}
class Child extends Parent{
	String school;
	Child(String name,int age,String school){
		super("madhan",50);
		this.name=name;
		this.age=age;
		this.school=school;
		this.show();
	}
	void show() {
		System.out.println("name = "+name+" age = "+age+" school = "+school);	
	}
}
public class MultiLevelInheritance {
	public static void main(String[] args) {
		Child obj=new Child("ram",12,"SRM");
	}
}
