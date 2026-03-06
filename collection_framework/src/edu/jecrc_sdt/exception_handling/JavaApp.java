package edu.jecrc_sdt.exception_handling;

public class JavaApp {
	public static void execution() {
//		int i=10;
//		System.out.println("i is: "+i);
//		int j=0;
//		System.out.println("j is: "+j);
//		try {
//			int k=i/j;
//			System.out.println("k is: "+k);
//		}
//		catch(ArithmeticException arithmeticException){
//			System.out.println("cannot divide any number by zero");
//		}
		
		
		
		String s=null;
		try {
			System.out.println(s+" "+s.length());
		}
		catch(NullPointerException nullPointerException) {
			System.out.println("cannot perform anything on null");
		}
		
	}
}
