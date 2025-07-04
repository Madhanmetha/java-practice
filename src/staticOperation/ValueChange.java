package staticOperation;

public class ValueChange {
	static int num = 10;

	public static void main(String[] args) {
		ValueChange vc = new ValueChange();
		ValueChange vc2 = new ValueChange();
		System.out.println(num);

		ValueChange.num = 15;
		ValueChange vc3 = new ValueChange();
		System.out.print(num);

	}

}
