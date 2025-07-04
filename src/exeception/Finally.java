package exeception;

public class Finally {
	public static void main(String[] args) {
		
		try {
			int a=11000;
			System.out.println(a/0);
			
		} catch(Exception e){
			System.out.println(e);
			
		}finally {
			System.out.println("Finally");
		}
		
		System.out.println("outside");
		
	}

}
