package edu.jecrc_sdt.set;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Scanner;


public class JavaApp {
	public static void execution() {
//		HashSet<Character> hs1=new HashSet<Character>();
//		hs1.add('a');
//		hs1.add('5');
//		hs1.add('I');
//		hs1.add('z');
//		hs1.add('*');
//		System.out.println(hs1);
//		
//		HashSet<Character> hs2=(HashSet<Character>) hs1.clone();
//		System.out.println(hs2);
//		System.out.println(hs1.equals(hs2));
//		System.out.println(hs1.hashCode());
//		System.out.println(hs2.hashCode());
		
		
//		HashSet hs=new HashSet();
//		hs.add(10);
//		hs.add(null);
//		hs.add(true);
//		hs.add('j');
//		hs.add(12.34);
//		hs.add("java");
//		hs.add(new Prodcut(1,"apsara","pencil",39.99));
//		System.out.println(hs);
		
		
//		HashSet<Character> hs=new HashSet<Character>();
//		hs.add('A');
//		hs.add('z');
//		hs.add('+');
//		hs.add('4');
//		hs.add('Z');
//		hs.add('a');
//		Iterator<Character> iterator=hs.iterator();
//		while(iterator.hasNext()) {
//			System.out.println(iterator.next());
//		}
//		hs.remove('+');
//		System.out.println(hs);
		
		
// wap to design and develop java app to achieve implementation of performing crud operations on students obj as per end users choice
		ArrayList<Student> al=new ArrayList<Student>();
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter the number of students:");
		int size=sc.nextInt();
		for(int i=0;i<size;i++) {
			System.out.println("enter details of student "+(i+1));
			
			System.out.println("enter id: ");
			int id=sc.nextInt();
			sc.nextLine();
			
			System.out.println("enter name: ");
			String name=sc.nextLine();
			
			System.out.println("enter gender: ");
			String gender=sc.nextLine();
			
			Student s=new Student(id,name,gender);
			al.add(s);
		}
		for(Student s:al) {
			System.out.println("=================");
			System.out.println("student details");
			System.out.println("-----------------");
			System.out.println("student id: "+s.getId());
			System.out.println("student name: "+s.getName());
			System.out.println("student gender: "+s.getGender());
		}
		
	}
}
