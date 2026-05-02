package com.collection;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.ListIterator;

public class ObjectStoreInArray {

	public static void main(String[] args) {
		
		
//		ArrayList<Student> students=new ArrayList<Student> (); 
//		students.add(new Student(1,"Shital","Pune"));
//		students.add(new Student(2,"Amruta","Pune"));
//		students.add(new Student(3,"Tanuja","Pune"));
//		students.add(new Student(4,"Rutuja","Rajuri"));
//		
//		for(Student ss:students)
//		{
//			System.out.println(ss.getId());
//			System.out.println(ss.getName());
//			System.out.println(ss.getAddress());
//			System.out.println("-------------------")
//		}
	
		
//		ArrayList<Employee> employee=new ArrayList<Employee> ();
//		employee.add(new Employee(1,"Shital","Female","IT","50000"));
//		employee.add(new Employee(2,"Amruta","Female","IT","60000"));
//		employee.add(new Employee(3,"Rutuja","Female","HR","100000"));
//		employee.add(new Employee(4,"Tejas","Male","CEO","70000"));
//		employee.add(new Employee(5,"Mauli","Male","IT","150000"));
//		
//		for(Employee e:employee)
//		{
//          System.out.println("ID          :"+e.getId());
//			System.out.println("Name        :"+e.getName().toUpperCase());
//			System.out.println("Gender      :"+e.getGender().toUpperCase());
//			System.out.println("Department  :"+e.getDep().toUpperCase());
//			System.out.println("Salary      :"+e.getSalary().toUpperCase());
//			System.out.println("------------------");
//		}
//		
//		Iterator<Employee> itr= employee.iterator();
//		while(itr.hasNext())
//		{
//			Employee e=itr.next();
//			System.out.println("Name        :"+e.getName().toUpperCase());
//			System.out.println("Gender      :"+e.getGender().toUpperCase());
//			System.out.println("Department  :"+e.getDep().toUpperCase());
//			System.out.println("Salary      :"+e.getSalary().toUpperCase());
//			System.out.println("------------------");
//		}
		
		//Using ListIterator
//		ListIterator<Employee> itr=employee.listIterator();
//		while(itr.hasNext())
//		{
//			Employee e=itr.next();
//			System.out.println("Name        : "+e.getName());
//			System.out.println("Gender      : "+e.getGender());
//			System.out.println("Department  : "+e.getDep());
//			System.out.println("Salary      : "+e.getSalary());
//			System.out.println("------------------");
//		}
				
				
//		ArrayList<Book> book=new ArrayList<Book> ();
//		book.add(new Book("OOPs","100","1000","Mulla Mam"));
//		book.add(new Book("DSA","150","1500","Kanade Mam"));
//		book.add(new Book("DELD","200","2000","HOD Mam"));
//		book.add(new Book("BCN","250","2500","Neha Mam"));
//		
		
		//iterate using for each loop
//		for(Book b:book)
//		{
//			System.out.println("Book Name     : "+b.getName());
//			System.out.println("Book Price    : "+b.getPrice());
//			System.out.println("Book Quantity : "+b.getQty());
//			System.out.println("Book Author   : "+b.getAuthor());
//			System.out.println("--------------------------------");
//		}
//		
		
		//Using only iterate
//		Iterator<Book> itr=book.iterator();
//		while(itr.hasNext())
//		{
//			Book b=itr.next();
//			System.out.println("Book Name     : "+b.getName());
//			System.out.println("Book Price    : "+b.getPrice());
//			System.out.println("Book Quantity : "+b.getQty());
//			System.out.println("Book Author   : "+b.getAuthor());
//			System.out.println("--------------------------------");
//		}
		
		//using ListIterator
//		ListIterator<Book> itr=book.listIterator();
//		while(itr.hasNext())
//		{
//			Book b=itr.next();
//			System.out.println("Book Name     : "+b.getName());
//			System.out.println("Book Price    : "+b.getPrice());
//			System.out.println("Book Quantity : "+b.getQty());
//			System.out.println("Book Author   : "+b.getAuthor());
//			System.out.println("--------------------------------");
//		}
		
		
		

	}

}
