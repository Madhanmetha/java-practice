package Digits;

public class Equal {

//	public static void main(String[] args) {
//		int a=10;
//		int b=20;
//		int c=a&b;
//		String d = (c==a) ? "same" : "not same";	
//		System.out.println(d);
//	}
//	WITH OUT "=" OPERATOR
	
	public static void main(String[] args) {
        int a=5,b=6;
        System.out.println((int)(a^b)>0?"not":"equal");
    }

}
