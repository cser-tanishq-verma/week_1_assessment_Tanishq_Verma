/**
 * 
 */
package edu.jecrc_sdt.questions;

/**
 * 
 */
import java.util.Scanner;
public class CharacterVerifier {
	public static void verify() {
		Scanner sc=new Scanner(System.in);
		System.out.println("enter value: ");
		char ch=sc.next().charAt(0);
		int a =(int)ch;
		if(a>=48 && a<=57) {
			System.out.println(a);
			System.out.println("its a digit");
		}
		else if(a>=65 && a<=90) {
			if(a=='A' || a=='E' || a=='I' || a=='O' || a=='U') {
				System.out.println(a);
				System.out.println("Its a capital alphabet and vowel");
			}
			else {
				System.out.println(a);
				System.out.println("its a captial alphabet and consonant");
			}
		}
		else if(a>=97 && a<=122) {
			if(a=='a' || a=='e' || a=='i' || a=='o' || a=='u') {
				System.out.println(a);
				System.out.println("Its a small alphabet and vowel");
			}
			else {
				System.out.println(a);
				System.out.println("its a small alphabet and consonant");
			}
		}
		else {
			System.out.println("its a symbol");
		}
	}
}
