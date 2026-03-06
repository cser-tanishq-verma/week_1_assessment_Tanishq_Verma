/**
 * 
 */
package edu.jecrc.getset;

/**
 * 
 */
public class Main {

	/**
	 * @param args
	 */
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Student s1=new Student();
		s1.setId(1);
		s1.setEmail("tanishq@email");
		s1.setName("tanishq");
		s1.setNumber(733977619);
		System.out.println(s1.getEmail());
		System.out.println(s1.getId());
		System.out.println(s1.getName());
		System.out.println(s1.getNumber());
		
	}

}
