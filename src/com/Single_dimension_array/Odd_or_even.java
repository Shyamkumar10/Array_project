package com.Single_dimension_array;

import java.util.Scanner;

public class Odd_or_even {
	public static void main(String[]args) {
//		Scanner sc= new Scanner (System.in);
//		System.out.println("enter the size of an array");
//		int size=sc.nextInt();
//		int arr[]= new int[size];
//		System.out.println("enter the elements");
//		for( int i=0;i<size;i++) {
//			arr [i]=sc.nextInt();
//		}
//				System.out.println("even numbers");
//				for( int i=0;i<arr.length;i++)
//		{ if(arr[i]%2==0)
//			System.out.println(arr[i]);
//		}
//				System.out.println("odd numbers");
//				for( int i=0;i<arr.length;i++)
//		{ if(arr[i]%2!=0)
//			System.out.println(arr[i]);
//		}
//	}
//
//}  
		
		Scanner sc=new Scanner(System.in);
		System.out.println("enter the size of an array");
		int size=sc.nextInt();
		int arr []= new int[size];
		System.out.println("enter the elements");
		for(int i=0;i<=size;i++) {
			arr[i]=sc.nextInt();
			
		}
		System.out.println("even numbers");
		for( int i=0;i<=arr.length;i++) 
			{
				if(arr[i]%2==0);
				System.out.println(arr[i]);
			}
		
		System.out.println("Enter the odd numbers");
		for( int i=0;i<=arr.length;i++) 
			{
				if(arr[i]%2!=0);
				System.out.println(arr[i]);
		
			}	

	}
}