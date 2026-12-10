package org.tnsif.cg.c2tc.oops;

abstract class ATM{
	void welcomeMessage() {  //concrete 
		System.out.println("Welcome to the ATM");
	}
	abstract void insertCard();   //abstract
	abstract void enterPin();
	abstract void withDraw();
	abstract void checkBalance();
}

class SBI extends ATM{

	@Override
	void insertCard() {
		// TODO Auto-generated method stub
		System.out.println("Card inserted successfully ");
		
	}

	@Override
	void enterPin() {
		// TODO Auto-generated method stub
		System.out.println("Pin entered successfully");
		
	}

	@Override
	void withDraw() {
		// TODO Auto-generated method stub
		System.out.println("Enter the amount to withdraw ");
		System.out.println("Please collect the cash");
		
	}

	@Override
	void checkBalance() {
		// TODO Auto-generated method stub
		System.out.println("your balance is displayed");
		
		
	}
	
}

public class AbstractionDemo {
	public static void main(String[] args) {
		 ATM sbi=new SBI();
		 sbi.welcomeMessage();
		 sbi.insertCard();
		 sbi.enterPin();
		 sbi.withDraw();
		 sbi.checkBalance();
		
	}

}
