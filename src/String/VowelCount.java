package String;
import java.util.*;
public class VowelCount {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		System.out.print("Enter the string = ");
		String ip=sc.nextLine();
		int count=0;
		for(int i=0;i<ip.length();i++) {
			char a=ip.charAt(i);
			if((a=='a'||a=='A') || (a=='e'||a=='E') || (a=='i'||a=='I') || (a=='o'|| a=='O' ) || (a=='u'|| a=='U')) {
				count++;
			}
		}System.out.println(count);
		
		
	}

}
