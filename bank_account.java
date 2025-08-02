package internship.com;

import java.util.Scanner;

interface operations{

	int withdraw(float amount);
	void deposit(float deposit);
	float checkBalance();
	
}
class ATM implements operations{
	
	float bal=0;
	
	
	public  int withdraw(float amount) {
		if(amount>bal)
	     	return 0;
		else
		{
			bal-=amount;
			return 1;
		}
	}

	
	public void deposit(float deposit) {
		bal+=deposit;
		
	}

	
	public float checkBalance() {
		
		return bal;
	}
	
}
public class bank_account {
	static Scanner sc=new Scanner(System.in);
	public static void program() {
		ATM atm=new ATM();
		int repeat_op=1;
		while(repeat_op==1) {
		System.out.println("Enter your choice  :\n1.Withdraw \n2.Deposit\n3.Check Balance");
		
		int ch=sc.nextInt();
		
		switch(ch) {
		
		case 1:
			System.out.println("Enter amount to withdraw ");
			float amt=sc.nextFloat();
			int success=atm.withdraw(amt);
			if(success== 1) {
				System.out.println("Money withdrawn successfully !!!!");
			}
			else {
				System.out.println("You don't have sufficient balance to withdraw money");
			}
			break;
			
			
		case 2:
			System.out.println("Enter amount to deposit ");
			float amt_depo=sc.nextFloat();
			atm.deposit(amt_depo);
			
				System.out.println("Money deposited  successfully !!!!");
			break;
			
			
		case 3:
			
			float avail_bal=atm.checkBalance();
			System.out.println("Your available balance is   "+avail_bal);
			break;
			
		default:
			System.out.println("Invalid choice");			
		}
		
		System.out.println("You want perform more operations ?\n1.Yes\n2.No");
		repeat_op=sc.nextInt();
		
	}
		System.out.println("Thank You!!!");
		}
	
	

	public static void main(String[] args) {
	program();
	}


}
