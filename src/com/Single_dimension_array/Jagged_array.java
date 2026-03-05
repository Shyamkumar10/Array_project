package com.Single_dimension_array;
import java.util.Scanner;


public class Jagged_array {
public static void main (String[]args) {
	Scanner sc=new Scanner(System.in);
	int jaggedArray[][]=new int[3][];
	jaggedArray[0]=new int[2];
	jaggedArray[1]=new int[3];
	jaggedArray[2]=new int[1];
	for( int i=0;i<jaggedArray.length;i++)
	{
		for(int j=0;j<jaggedArray[i].length;j++) {
			System.out.println("enter the elements in array at position["+i+"]["+j+"]");
			jaggedArray[i][j]=sc.nextInt();
		}
	}for(int i=0;i<jaggedArray.length;i++) {
		for(int j=0;j<jaggedArray[i].length;j++)
		{
			System.out.print(jaggedArray[i][j]+" ");	
		}
	System.out.println();
	}
}

}