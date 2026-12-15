package org.tnsif.cg.c2tc.userdefinedinput;
import java.util.Scanner;

public class ScannerclassDemo {

	public static void main(String[] args) {
		Scanner input=new Scanner(System.in);
		System.out.print("Enter your Name: ");
		String studentName= input.nextLine();
		System.out.print("Enter your age: ");
		int age=input.nextInt();
		System.out.println("Student Name: " + studentName);
		System.out.println("Student age: "+ age);
		input.close();
	}

}
