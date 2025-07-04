package encapsulation;
class Atm{
	private int amount;
	private int balance;
	void deposit(int amount) {
		this.amount=amount;
		amount+=balance;
		
	}
	void withdrawl(int balance) {
		amount-=balance;
	}
	void display() {
		System.out.println(amount);
	}
}
public class Main {

	public static void main(String[] args) {
		Atm a=new Atm();
		System.out.println("ss"+a);
		a.deposit(300);
		a.withdrawl(10);
		a.display();

		
	}

}
