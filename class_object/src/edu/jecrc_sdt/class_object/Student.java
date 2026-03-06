package edu.jecrc_sdt.class_object;

import java.util.Objects;

public class Student {
	int id;
	String name;
	String mail;
	long number;
	@Override
	public String toString() {
		return "Student [id=" + id + ", name=" + name + ", mail=" + mail + ", number=" + number + "]";
	}
	@Override
	public int hashCode() {
		return Objects.hash(id, mail, name, number);
	}
	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		Student other = (Student) obj;
		return id == other.id && Objects.equals(mail, other.mail) && Objects.equals(name, other.name)
				&& number == other.number;
	}
	
}
