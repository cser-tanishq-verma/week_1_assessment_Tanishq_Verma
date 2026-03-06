package edu.jecrc_sdt.array;
import java.util.Scanner;
public class JavaApp {
	public static void execution() {
//		int[] array;
//		array=new int[5];
//		System.out.println(array);
//		System.out.println(array.length);
//		int data=1;
//		for(int i=0;i<array.length;i++) {
//			array[i]=data;
//			data++;
//		}
////		for(int i=0;i<array.length;i++) {
////			System.out.println(i);
////		}
//		
//		for(int i : array) {
//			System.out.println(i);
//		}
		
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter Size of Array");
		int size= sc.nextInt();
		int[] array=new int[size];
		for(int i=0;i<array.length;i++)	{
			System.out.println("Enter elements: ");
			array[i]=sc.nextInt();
		}
		System.out.println("Elements of 1d array");
		for(int i: array) {
			System.out.print(i);
			System.out.println();
		}
		sc.close();
	}
}
