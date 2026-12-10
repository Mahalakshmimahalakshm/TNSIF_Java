package org.tnsif.cg.c2tc.oops;

public class ObjectDemo_FoodItem {
	String name;
	double price;
	String category;
	
	void displayDetails() {
		System.out.println("Food Name: "+ name);
		System.out.println("Price: "+price);
		System.out.println("Category: "+ category);
		System.out.println("---------------");
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		ObjectDemo_FoodItem item1=new ObjectDemo_FoodItem();
		item1.name="veg burger";
		item1.price=229.44;
		item1.category="Fast Food";
		
		ObjectDemo_FoodItem item2=new ObjectDemo_FoodItem();
		item2.name="Pizza";
		item2.price=239.44;
		item2.category="Italian";
		
		ObjectDemo_FoodItem item3=new ObjectDemo_FoodItem();
		item3.name="coffee";
		item3.price=99.44;
		item3.category="Beverage";
		
		item1.displayDetails();
		item2.displayDetails();
		item3.displayDetails();
		

	}

}
