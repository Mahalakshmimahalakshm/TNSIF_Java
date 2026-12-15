package org.tnsif.cg.c2tc.oops;

class Employee5{
	int employeeID;
	String employeeName;
	String department;
	double salary;
	
	Employee5(){
		
	}
	
	Employee5(int employeeID, String employeeName){
		this.employeeID=employeeID;
		this.employeeName=employeeName;
	}
	
	Employee5(int employeeID, String employeeName, String department){
		this.employeeID=employeeID;
		this.employeeName=employeeName;
		this.department=department;
	}
	
	Employee5(int employeeID,String employeeName,String department,double salary){
		this.employeeID=employeeID;
		this.employeeName=employeeName;
		this.department=department;
		this.salary=salary;
	}
	
	void displayDetails() {
		System.out.println("EmployeeID: "+ employeeID);
		System.out.println("Employee Name: "+employeeName);
		System.out.println("Department: "+ department);
		System.out.println("Salary: "+ salary);
		System.out.println("--------");
	}
}

public class ConstructorOverloadingDemo {

	public static void main(String[] args) {
		Employee5 emp1=new Employee5();
		
		Employee5 emp2=new Employee5(101,"Lokesh","Sales");
		
		Employee5 emp3=new Employee5(102,"Hema");
		
		Employee5 emp4=new Employee5(103,"Sushma","HR",34000.0);
		
		emp1.displayDetails();
		emp2.displayDetails();
		emp3.displayDetails();
		emp4.displayDetails();

	}

}
