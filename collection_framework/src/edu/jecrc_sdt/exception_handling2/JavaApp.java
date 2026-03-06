package edu.jecrc_sdt.exception_handling2;
import java.util.*;
public class JavaApp {
	public static void execution() {
//		try {
//			ArrayList<Integer> al=new ArrayList<Integer>();
//			for(int i=0;i<=5;i++) {
//				al.add(i);
//			}
//			for(int i=0;i<=al.size();i++) {
//				System.out.println(al.get(i));
//			}
//			
//			int[] array=new int[5];
//			int data=1;
//			for(int i=0;i<array.length;i++) {
//				array[i]=data;
//				data++;
//			}
//			for(int i=0;i<=array.length;i++) {
//				System.out.println(array[i]);
//			}
//			
//			String string="java";
//			for(int i=0;i<=string.length();i++) {
//				System.out.println(string.charAt(i));
//			}
//		}
//		catch(Throwable throwable) {
//			throwable.printStackTrace();
//			System.out.println("execption handled");
//		}
		
		
		
		Scanner sc=new Scanner(System.in);
		try {
			System.out.println("enter your id: ");
			int id=sc.nextInt();
			System.out.println("enter your name: ");
			String name=sc.next();
			System.out.println("Id: "+id);
			System.out.println("Name: "+name);
		}
		catch(Throwable throwable){
			throwable.printStackTrace();
			System.out.println("invalid input");
		}
		finally {
			sc.close();
			System.out.println("resource closed");
		}
	}
}
