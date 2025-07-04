package String;

public class ToggleString {

	public static void main(String[] args) {
		String a=new String();
		a="AAAAAaaaaa";
		
		for(int i=0;i<a.length();i++) {
			if(a.charAt(i)>=97) {
				System.out.print((char)(a.charAt(i)-32));
			}else {
				System.out.print((char)(a.charAt(i)+32));

			} 
		}
	}
}
