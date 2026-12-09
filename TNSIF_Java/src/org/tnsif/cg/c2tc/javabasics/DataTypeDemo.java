package org.tnsif.cg.c2tc.javabasics;

public class DataTypeDemo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		//Primitive
		int orderId=101;
		double price=299.99;
		boolean isDelivered=false;
		char rating='A';
		float Deliverydistance=5.3f;
		long deliveryBoyMobile=8363538289L;
		byte deliverTime=45;
		short restaurantID=12;
		
		//Non-primitive
		String customerName="Lakshmi";
		String[] foodItems= {"Burger","Fries","Pizza"};
		
		System.out.println("order summary");
		System.out.println("Customer Name: " + customerName);
		System.out.println("Order ID: " + orderId);
		System.out.println("Restaurant ID: " + restaurantID);
		System.out.println("Delivery Boy Contact: " + deliveryBoyMobile);
		System.out.println("Food Items :");
		
		for(String item:foodItems) {
			System.out.println(" -"+ item);
		}
		System.out.println("Total price: " + price);
		System.out.println("Delivery Distance: " + Deliverydistance);
		System.out.println("Expected Time: " + deliverTime);
		System.out.println("Is Delivered: " + isDelivered);
		System.out.println("Rating: " + rating);
	}

}
