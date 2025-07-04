package Pattern;


public class Square {

	public static void main(String[] args) {
		
		Input obj=new Input();
		int a=obj.getInput();
		
		for(int i=0;i<=a;i++) {
			for(int j=0;j<=a;j++) {
				System.out.print("* ");
			}
			System.out.println("");
			
		}

		
	}

}
