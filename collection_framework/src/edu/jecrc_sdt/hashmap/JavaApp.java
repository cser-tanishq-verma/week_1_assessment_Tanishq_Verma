package edu.jecrc_sdt.hashmap;

import java.util.Collection;
import java.util.HashMap;
import java.util.Set;

public class JavaApp {
	public static void execution() {
//		HashMap<Integer,Double> hm1=new HashMap<Integer, Double>();
//		hm1.put(1, 11.11);
//		hm1.put(2, 22.22);
//		hm1.put(3, 33.33);
//		hm1.put(4, 44.44);
//		System.out.println(hm1);
//		
//		HashMap<Integer,Double> hm2=(HashMap<Integer, Double>) hm1.clone();
//		System.out.println(hm2);
//		
//		System.out.println(hm1.equals(hm2));
//		System.out.println(hm1.hashCode());
//		System.out.println(hm2.hashCode());
		
		
//		HashMap hm=new HashMap();
//		hm.put(1,12.34);
//		hm.put('j', "java");
//		hm.put(12.34, 10);
//		System.out.println(hm);
		
		
		HashMap<Integer,Double> hm1=new HashMap<Integer, Double>();
		hm1.put(1, 11.11);
		hm1.put(-2, -22.22);
		hm1.put(3, 33.33);
		hm1.put(-4, -44.44);
		System.out.println(hm1);
		Set<Integer> keys=hm1.keySet();
		System.out.println(keys);
		Collection<Double> values=hm1.values();
		System.out.println(values);
		
		hm1.replace(3,30.30);
		System.out.println(hm1);
		hm1.remove(-4);
		System.out.println(hm1);
	}
}
