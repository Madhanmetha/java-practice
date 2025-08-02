package String;

public class RemoveSpace {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String ip="a b  d  c";

		char[] arr=ip.toCharArray();
		StringBuilder ans=new StringBuilder();
		for(int i=0;i<ip.length();i++) {
			char b=ip.charAt(i);
			if(b!=' ') ans.append(arr[i]);
		}
		System.out.println(ans);
		
		
		
		
		
		
//		for(int i=0;i<arr.length;i++) {
//			if(arr[i]!=' ') {
//				ans.append(arr[i]);
//			}
//		}System.out.println(ans);
	}

}
