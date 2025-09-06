package arrays;

import java.util.Scanner;

public class Array4 {

	public static void main(String[] args) {
		
		System.out.println("Program for taking input as a array from User.......\n");
		
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Enter your Array Size :");
		
		int size = sc.nextInt();
		
		int arr[] = new int[size];
		
		//int arr[] = new int[5];
		
		System.out.println("Enter your" + " " +  arr.length +" " + " Inputs......");
		
		for(int i=0; i<arr.length; i++)
		{
			arr[i] = sc.nextInt();
		}
		
		System.out.println("Results :");
		
		for(int d:arr)
		{
			System.out.println(d);
		}
	}

}
