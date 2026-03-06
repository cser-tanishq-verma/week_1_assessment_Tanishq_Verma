/**
 * 
 */
package edu.jecrc_sdt.questions;

/**
 * 
 */
import java.util.Scanner;
public class NumberVerifier {
	public static void verify() {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter number:");
		int n = sc.nextInt();
		if(n<0) {
			if(n%2==0) {
				System.out.println(n);
				System.out.println("Number is negative and even");
			}
			else {
				System.out.println(n);
				System.out.println("Number is negative and odd");
			}
		}
		else if(n>0) {
			if(n%2==0) {
				System.out.println(n);
				System.out.println("Number is positive and even");
			}
			else {
				System.out.println(n);
				System.out.println("Number is positive and odd");
			}
		}
		else {
			System.out.println(n);
			System.out.println("Number is zero");
		}
	sc.close();
	}	
}
