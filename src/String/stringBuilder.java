package String;
import java.util.*;

public class stringBuilder {
	public static void main(String[] args) {
		StringBuilder name=new StringBuilder();
		name.append("ma");System.out.println(name);
		name.append("an");System.out.println(name);
		name.insert(2, "dha");System.out.println(name);
		name.delete(4,5);System.out.println(name);
		name.replace(6, 7, " S");System.out.println(name);
		System.out.println(name.capacity());
		name.reverse();System.out.println(name);
	}

}
