package restaurant;

import java.io.Serializable;

public class Dish implements Serializable,Comparable<Dish>{
	 int id;
	 private String name;
	 private double price;
	 private String description;
	 public Dish(int id, String name, double price, String description) {
		super();
		this.id = id;
		this.name = name;
		this.price = price;
		this.description = description;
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
	 public double getPrice() {
		 return price;
	 }
	 public void setPrice(double price) {
		 this.price = price;
	 }
	 public String getDescription() {
		 return description;
	 }
	 public void setDescription(String description) {
		 this.description = description;
	 }
	 @Override
	 public int compareTo(Dish d) {
		// TODO Auto-generated method stub
		return Double.compare(price,d.price );
		
	 }
	 @Override
	 public boolean equals(Object obj) {
		// TODO Auto-generated method stub
		 
		 if(this== obj)
			 return true;
		 
		 if(obj==null || getClass() !=obj.getClass())
			 return false;
		 
		 Dish d=(Dish) obj;
		 return this.id ==d.id;
	 }
	 @Override
	 public int hashCode() {
		// TODO Auto-generated method stub
		return Integer.hashCode(id);
	 }
	 @Override
	 public String toString() {
		// TODO Auto-generated method stub
		return id+"-"+name+"-"+price+"-"+description;
	 }
	 
	 
	 
	 
	 
	 

}
