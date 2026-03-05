package com.Single_dimension_array;

public class Sum_of_numbers {
	public static void main (String[]args) {
	int arr[]= {1,2,3,4,5,6};
	int sum=0;
	for(int i=0;i<arr.length;i++)
	 System.out.println(arr[i]);
	{
		for(int j:arr)
		{
			sum += j;
		}
		System.out.println("sum of numbers is"+sum);
	}
	}
}
