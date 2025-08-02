package linkedList;
class Node{
	int val;
	Node nextVal;
	
	Node(int val){
		this.val=val;
		this.nextVal=null;
	}
}
public class Demo {

	public static void main(String[] args) {

		Node head=new Node(5);
		head.nextVal=new Node(2);

		Node checker=head;
		while(checker!=null) {
			System.out.println(checker.val);
			checker=checker.nextVal;
		}
		
	}

}
