package edu.jecrc_sdt.list;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.ListIterator;
public class JavaApp {
	public static void execution() {
//		ArrayList<Integer> al1=new ArrayList<Integer>();
//		al1.add(1);
//		al1.add(-2);
//		al1.add(3);
//		al1.add(-4);
//		al1.add(5);
//		al1.add(-6);
//		System.out.println(al1);
//		ArrayList<Integer> al2= (ArrayList<Integer>) al1.clone();
//		System.out.println(al2);
//		System.out.println(al1.equals(al2));
//		System.out.println(al1.hashCode());
//		System.out.println(al2.hashCode());
		
		
//		ArrayList al=new ArrayList();
//		al.add(null);
//		al.add(10);
//		al.add(10);
//		al.add(true);
//		al.add('j');
//		al.add("java");
//		al.add(12.97);
//		al.add(new Product(1,"apsara","pencil",12.34));
//		System.out.println(al);
		
		
		ArrayList<Integer> al1=new ArrayList<Integer>();
		al1.add(1);
		al1.add(2);
		al1.add(3);
		al1.add(4);
		System.out.println(al1);
		al1.add(2,69);
		al1.addFirst(000);
		al1.addLast(999);
		System.out.println("forward");
		Iterator<Integer>data=al1.iterator();
		while(data.hasNext()) {
			System.out.println(data.next());
		}
		System.out.println("backward");
		ListIterator<Integer>ldata=al1.listIterator(7);
		while(ldata.hasPrevious()) {
			System.out.println(ldata.previous());
		}
		
		
		
		
		
	}
}
