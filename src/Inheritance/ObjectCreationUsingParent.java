package Inheritance;

class Animal {
	void eat() {
		System.out.println("It can eat");
	}
	
}

class Cat extends Animal{
	void drink() {
		System.out.println("It drinks Milk");
		

	}
}

class Dog extends Animal{
	void bark() {
		System.out.println("It barks");
	}
}

public class ObjectCreationUsingParent {

	public static void main(String[] args) {
		
		Animal a=new Animal();
		a.eat();
		
		Cat b=new Cat();
		b.eat();
		b.drink();
		
		
	}

}
