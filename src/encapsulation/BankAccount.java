package encapsulation;

public class BankAccount {
	
	
	
	private int accNumber;
	private String accHolder;
	private int balance;
	int withdraw=9;
	
	public BankAccount(int accNumber,String accHolder,int balance) {
		this.accNumber=accNumber;
		this.accHolder=accHolder;
		this.balance=balance;
	}
	
	
	 void Deposite(int balance) {
		this.balance+=balance;
		System.out.println("Total amount = "+this.balance);
		
	}
	 
	void Withdrawal(int withdraw) {
		this.withdraw=withdraw;
		if(withdraw>balance) {
			System.out.println("error");
		}
		
		if(withdraw<0) {
			System.out.println("error");
		}
		
		if(withdraw<balance) {
			this.balance-=withdraw;
			
		}
		
	}
	
	void Display() {
		System.out.println("After Withdrawing = "+withdraw);
		System.out.println("current balance = "+balance);
	

	}
	
	public static void main(String[] args) {
		BankAccount obj=new BankAccount(1234,"madhan",1000);
		obj.Deposite(100);
		obj.Withdrawal(10);
		obj.Display();
		
		BankAccount obj1=new BankAccount(1234,"madhan",0);
		obj.balance=100;
		obj1.Withdrawal(11);
		obj1.Display();


	}

}
