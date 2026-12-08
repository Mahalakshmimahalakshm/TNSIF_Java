package org.tnsif.cg.c2tc.javabasics;

public class VariableDemo {
	int price=500;
	void print() {
		String msg="Thank you for shopping";
		System.out.println(msg);
	}
	static String message="Welcome to capgemini coding center";

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		VariableDemo obj=new VariableDemo();
		System.out.println(obj.price);
		obj.print();
		System.out.println(message);
		

	}

}
