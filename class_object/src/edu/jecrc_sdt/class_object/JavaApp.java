package edu.jecrc_sdt.class_object;

public class JavaApp {
	public static void execution() {
		Product p1=new Product(1,"Apsara","Pencil",29.99);
		System.out.println(p1.toString());
		
		Product p2=new Product(1,"Apsara","Pencil",29.99);
		System.out.println(p2.toString());
		
		System.out.println(p1.equals(p2));
		System.out.println(p1.hashCode());
		System.out.println(p2.hashCode());
		
	}
}
