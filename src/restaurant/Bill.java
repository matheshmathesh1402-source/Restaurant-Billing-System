package restaurant;

import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.io.Serializable;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;

import java.util.Collection;
import java.io.FileOutputStream;
import java.io.ObjectOutputStream;
import java.io.FileInputStream;
import java.io.ObjectInputStream;

public class Bill implements Serializable {
	private ArrayList<Dish>dishes;
	
	private int order_no;
	private LocalDate date;
	private LocalTime time;
	public Bill(int order_no) {
	    this.order_no = order_no;
	    this.dishes = new ArrayList<>();
	    this.date = LocalDate.now();
	    this.time = LocalTime.now();
	}
	public ArrayList<Dish> getDishes() {
		return dishes;
	}
	public void setDishes(ArrayList<Dish> dishes) {
		this.dishes = dishes;
	}
	public int getOrder_no() {
		return order_no;
	}
	public void setOrder_no(int order_no) {
		this.order_no = order_no;
	}
	public LocalDate getDate() {
		return date;
	}
	public void setDate(LocalDate date) {
		this.date = date;
	}
	public LocalTime getTime() {
		return time;
	}
	public void setTime(LocalTime time) {
		this.time = time;
	}
	
	public synchronized void addDish(Dish dish) {
		dishes.add(dish);
	}
	
	public synchronized boolean removeDish(int id) {
		Iterator<Dish> itr=dishes.iterator();
		
		while(itr.hasNext()) {
			Dish d=itr.next();
			if(d.getId()==id) {
				itr.remove();
				return true;
				
			}
		}
		return false;
		
	}
	//search
	public Dish search(int id) {
		for (Dish d : dishes) {
			if(d.getId()==id) {
				return d;
				
			}
			
		}
		return null;
	}
	//sortbyprice
	public synchronized void sortByPrice() {
		Collections.sort(dishes);
	}
	//total
	public double calculateTotal() {
		double total =0;
		for (Dish d : dishes) {
			total +=d.getPrice();
			
		}
		return total;
	}
	
	public synchronized void generateBill() throws NoDishException, IOException {

	    if (dishes.isEmpty()) {
	        throw new NoDishException("No dishes added to generate bill.");
	    }

	    double total = calculateTotal();
	    double sgst = total * 0.05;
	    double cgst = total * 0.05;
	    double finalAmount = total + sgst + cgst;

	    PrintWriter pw = new PrintWriter(new FileWriter(order_no + ".txt"));

	    pw.println("-----------------------------");
	    pw.println("Date : " + date);
	    pw.println("Time : " + time);
	    pw.println("Order No : " + order_no);
	    pw.println("-----------------------------");
	    pw.println("Dish\t\tPrice");

	    for (Dish d : dishes) {
	        pw.println(d.getName() + "\t\t" + d.getPrice());
	    }

	    pw.println("-----------------------------");
	    pw.println("Total : " + total);
	    pw.println("SGST (5%) : " + sgst);
	    pw.println("CGST (5%) : " + cgst);
	    pw.println("-----------------------------");
	    pw.println("Amount to be Paid : " + finalAmount);

	    pw.close();

	    System.out.println("Bill generated successfully.");
	}
	public void saveBill() throws IOException {

	    ObjectOutputStream oos =
	            new ObjectOutputStream(new FileOutputStream(order_no + ".dat"));

	    oos.writeObject(this);
	    oos.close();

	    System.out.println("Bill object saved successfully.");
	}
	
	public static Bill readBill(String fileName)
	        throws IOException, ClassNotFoundException {

	    ObjectInputStream ois =
	            new ObjectInputStream(new FileInputStream(fileName));

	    Bill bill = (Bill) ois.readObject();
	    ois.close();

	    return bill;
	}

}

