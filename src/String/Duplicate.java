package String;

public class Duplicate {
	public static void main(String[] args) {
		String s1="aaababsne";
		char arr1[]=s1.toCharArray();
		boolean visited[]=new boolean[arr1.length];
		
		for(int i=0;i<arr1.length;i++) {
			if(visited[i]==true) continue;
			
			int count=1;
			for(int j=i+1;j<arr1.length;j++) {
				if(arr1[i]==arr1[j]) {
					count++;
					visited[j]=true;
				}
			}
			if (count >0) {
                System.out.print(arr1[i]);
            }
		}
	}
}
