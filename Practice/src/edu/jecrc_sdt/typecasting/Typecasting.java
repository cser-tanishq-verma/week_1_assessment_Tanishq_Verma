package edu.jecrc_sdt.typecasting;

public class Typecasting {
//	public static void widening() {
//		int i='A';
//		System.out.println("i is: "+i);
////		double d=i;
////		System.out.println("d is: "+d);
//		System.out.println();
//	}
//	public static void narrowing() {
//		char c=(char)122;
//		System.out.println("d is: "+c);
////		int i=(int)d;
////		System.out.println("i is: "+i);
//		System.out.println();
//	}
	public static void boxing() {
		int i=10;
		System.out.println("i is: "+i);
		Integer I=Integer.valueOf(i);
		System.out.println("I is: "+I);
		System.out.println();
	}
	public static void autoboxing() {
		int i=10;
		System.out.println("i is: "+i);
		Integer I=i;
		System.out.println("I is: "+I);
		System.out.println();
	}
	public static void unboxing() {
		Integer I=Integer.valueOf(10);
		System.out.println("I is: "+I);
		int i=I.intValue();
		System.out.println("i is: "+i);
		System.out.println();
	}
	public static void autounboxing() {
		Integer I=Integer.valueOf(10);
		System.out.println("I is: "+I);
		int i=I;
		System.out.println("i is: "+i);
		System.out.println();
	}
}
