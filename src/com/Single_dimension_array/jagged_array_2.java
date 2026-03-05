package com.Single_dimension_array;

import java.util.Scanner;
public class jagged_array_2 {

	public static void main(String []args) {
		Scanner sn=new Scanner(System.in);
		System.out.println("Enter the number of players");
		int numplayers =sn.nextInt();
		sn.nextLine();
		int[][] arr=new int[numplayers][];
		String[] players=new String[numplayers];
		for(int i=0;i<numplayers;i++) 
		{
			System.out.println("enter the name of the player"+(i+1)+":");
			
			players[i]=sn.nextLine();
		
			System.out.println("Enter the number of matches for"+players[i]+":");
			
			int match=sn.nextInt();
			
			arr[i]=new int[match];
			
			for (int j=0;j<arr[i].length;j++) 
			{
				System.out.println("Enter the scaore of the match"+(j+1)+":");
				arr[i][j]=sn.nextInt();
			}
			sn.nextLine();
		}
	System.out.println("score of player");
	for(int i=0;i<players.length;i++)
	{
		System.out.println(players[i]+":");
		
		for(int j=0;j<arr[i].length;j++) 
		{
			System.out.print(arr[i][j]+"\t");
		}
		System.out.println();
	}
	sn.close();

   } 
}
   
  

	

