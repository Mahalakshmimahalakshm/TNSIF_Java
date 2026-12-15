package org.tnsif.cg.c2tc.userdefinedinput;
import java.util.Scanner;
public class ScannerCharDemo {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.print("Enter a string: ");
		char ch=sc.next().charAt(0);
		System.out.println("First character of the string: "+ ch);
		sc.close();
	}

}
