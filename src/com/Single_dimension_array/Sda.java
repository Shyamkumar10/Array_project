package com.Single_dimension_array;

import java.util.Scanner;

public class Sda {
	public static void main(String[]args) {
		Scanner sn=new Scanner(System.in);
		System.out.println("enter the size of array");
		int size=sn.nextInt();
		int[] array=new int[size];
		for(int i=0;i<size;i++)
		{
			System.out.println("enter the elements:"+(i+1));
			array[i]=sn.nextInt();
			
		}
		System.out.println("Enter the elements in array:");
	
	
	   for(int i=0;i<array.length;i++)
	   {
		   System.out.println(array[i]);
	}
	}

}
