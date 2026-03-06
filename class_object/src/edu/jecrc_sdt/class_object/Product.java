package edu.jecrc_sdt.class_object;

public class Product {
	int id;
	String brand;
	String name;
	double price;
	public Product(int id, String brand, String name, double price) {
		this.id = id;
		this.brand = brand;
		this.name = name;
		this.price = price;
	}
	@Override
	public String toString() {
		return "Id: "+id+",Brand: "+brand+",Name: "+name+",Price: "+price;
	}
	@Override
	public boolean equals(Object obj) {
		Product p=(Product) obj;
		if(this.id==p.id && this.brand.equals(p.brand) && this.name.equals(p.name) && this.price==p.price) {
			return true;
		}
		else {
			return false;
		}
	}
	@Override
	public int hashCode() {
		return java.util.Objects.hash(id,brand,name,price);
	}
	
}
