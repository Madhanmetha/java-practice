package operator;

public class first {

	public static void main(String[] args) {
		int a=10;
		int b=++a; //11
		System.out.println(a);
		a=a++ + ++b;//23
		b=b++;//12
		System.out.println(a);
		System.out.println(b);

	}

}
