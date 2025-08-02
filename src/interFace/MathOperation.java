package interFace;

public interface MathOperation {
	 static void addValue(int a,int b) {
		int c=a+b;
		System.out.println(c);
	}
	static int subValue(int a,int b) {
		int c=a-b;
		return c;
	}
	
	public static void main(String[] args) {
		MathOperation.addValue(9,10);
		System.out.println(subValue(10,2));
	}
}
