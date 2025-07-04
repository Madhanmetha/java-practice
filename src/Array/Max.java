package Array;

public class Max {

	public static void main(String[] args) {
		int mark[]= {1,2,3,4,5};
		int max=0;
		for(int i=0;i<mark.length;i++) {
			if(max<mark[i]) {
				max=mark[i];
			}
		}
		System.out.print(max);
		

}
}