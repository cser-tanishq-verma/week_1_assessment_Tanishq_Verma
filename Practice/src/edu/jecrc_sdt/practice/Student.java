/**
 * 
 */
package edu.jecrc_sdt.practice;

/**
 * 
 */
public class Student {
	private int id;
	private String name;
	private String mailid;
	private long conatct_number;
	private Project project;
	
	public Student() {
		
	}
	
	public Student(int id,String name,String mailid,long contact_number) {
		this.setId(id);
		this.setName(name);
		this.setMailid(mailid);
		this.setConatct_number(contact_number);
	}

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getMailid() {
		return mailid;
	}

	public void setMailid(String mailid) {
		this.mailid = mailid;
	}

	public long getConatct_number() {
		return conatct_number;
	}

	public void setConatct_number(long conatct_number) {
		this.conatct_number = conatct_number;
	}

	public Project getProject() {
		return project;
	}

	public void setProject(Project project) {
		this.project = project;
	}
	
	public void displayStudentDetails() {
		System.out.println("Student Details");
		System.out.println("----------------");
		System.out.println("id= "+id);
		System.out.println("name= "+name);
		System.out.println("mailid= "+mailid);
		System.out.println("conatct_number= "+conatct_number);
	}
	
	public void createProject(Project project) {
		if(project!=null) {
			if((project.getId()!=0)&&(project.getName()!=null)&&(project.getDescription()!=null)) {
				this.project=project;
				System.out.println("Project Created!");
			}
		}
		else {
			System.out.println("Project already exists!");
		}
	}
	
	public void readProject() {
		this.project.displayProject();
	}
	
	public void updateProject(int id,String name,String description) {
		if((id!=0)&&(name!=null)&&(description!=null)) {
			if(this.getProject().getId()==id) {
				this.getProject().setName(name);
				this.getProject().setDescription(description);
				System.out.println("Project Updated!");
			}
			else {
				System.out.println("Project not Updated!");
			}
		}
	}
	
	public void deleteProject(int id) {
		if(id!=0) {
			if(this.getProject().getId()==id) {
				this.project=null;
				System.out.println("Project Deleted!");
			}
			else {
				System.out.println("Project not Deleted!");
			}
		}
	}
		
}
