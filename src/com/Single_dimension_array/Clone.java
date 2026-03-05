package com.Single_dimension_array;

public class Clone {
	
	public static void main(String args[]) {
		int arr[]= {33,3,4,5};
		System.out.println("printing orginal array:");
		for(int i:arr)
			System.out.println(i);
		System.out.println("printing the clone array:");
		int carr[]=arr.clone();
		for(int i:carr)
			System.out.println(i);
		System.out.println("are both are equal?");
		System.out.println(arr==carr);
	}

}
