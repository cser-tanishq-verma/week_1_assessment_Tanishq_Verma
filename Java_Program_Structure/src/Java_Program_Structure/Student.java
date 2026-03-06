/**
 * 
 */
package Java_Program_Structure;

/**
 * 
 */
public class Student {
	int id;
	String name;
	int number;
	String emailid;
	Student(int id,String name,String emailid,int number){
		this.id=id;
		this.name=name;
		this.emailid=emailid;
		this.number=number;
	}
	static String city;
	static String state;
	public void display() {
	System.out.println("id: "+id);
	System.out.println("name: "+name);
	System.out.println("emailid: "+emailid);
	System.out.println("city: "+city);
	System.out.println("state: "+state);
	System.out.println();
	}
}
