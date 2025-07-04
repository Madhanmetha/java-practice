package Control_Statement;
import java.util.*;

public class WaterFlowTask {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.print("Enter Water Level = ");

		int level=sc.nextInt();
		
		if(level<-10||level>120) {
			System.out.println("Invalid In[put");
		}
		
		if(0 < level&&level<=19) {
			System.out.println("Water critically low. Refill soon.");
		}else if(20<=level&& level<=39) {
			System.out.println("Water level low. Consider refilling");
		}else if(40<level&& level<=80) {
			System.out.println("Water level normal.");
		}else if(81<level&& level<=95) {
			System.out.println(" Water level high. Monitor closely");
		}else if(96<level&& level<=100) {
			System.out.println("Water tank almost full! Check for overflow");
		}else {
			System.out.println("System Alert: Potential overflow risk!");

		}
	}

}
