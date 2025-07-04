package String;

import java.util.Arrays;

public class CountOfTheCharecter {


		public static void main(String[] args) {
			String s1="aaababsne";
			char arr1[]=s1.toCharArray();
			boolean visited[]=new boolean[arr1.length];
			int max[] =new int[arr1.length];
			
			for(int i=0;i<arr1.length;i++) {
				if(visited[i]==true) continue;
				
				int count=1;
				for(int j=i+1;j<arr1.length;j++) {
					if(arr1[i]==arr1[j]) {
						count++;
						visited[j]=true;
//						System.out.println(count);
					}
					max[i]=count;
				}
				if (count >0) {
//	                System.out.print(arr1[i]);
	            }
			}
			int a=0;
			for(int i:max) {
				
				if (max[i] > a) {
	                a = max[i]; // Update max if a larger element is found
	            }
			}
            System.out.print(a);

		}
	}

