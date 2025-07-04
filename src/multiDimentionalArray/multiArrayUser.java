package multiDimentionalArray;
import java.util.Scanner;

public class multiArrayUser {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int a[][]=new int[3][];
		Scanner sc=new Scanner(System.in);
		a[0]=new int[2];
		a[1]=new int[5];
		a[2]=new int[3];
		
//		FOR INPUT
		
		
		for(int row=0;row<a.length;row++) {
			for(int col=0;col<a[row].length;col++) {
				a[row][col]=sc.nextInt();
			}
		}

		
//		FOR PRINTING
		
		for(int row=0;row<a.length;row++) {
			for(int col=0;col<a[row].length;col++) {
				System.out.print(a[row][col]+" ");
			}System.out.println();
		}
	}

}
