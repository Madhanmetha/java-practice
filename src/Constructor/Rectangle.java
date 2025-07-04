package Constructor;

public class Rectangle {
	int length;
	int breath;
	String name;
	
	
	String add(String name) {
		this.name=name;
		return name;
	}
	Rectangle(){
		System.out.println("Default Constructor Called");	
	}
	
	Rectangle(int length,int breath){
		this();

		this.length=length;
		this.breath=breath;
//		this.display();
		System.out.println("length = "+length+" breath = "+breath);

	}

	void display(){
		
		System.out.println("length = "+length+" breath = "+breath);
		
	}
	public static void main(String[] args) {

		Rectangle r=new Rectangle(10,20);
		r.display();
	}

}
