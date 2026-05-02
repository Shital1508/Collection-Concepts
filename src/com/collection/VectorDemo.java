package com.collection;
import java.util.Vector;
import java.util.Iterator;
import java.util.ListIterator;

public class VectorDemo {
	public static void main(String [] args) { 
		
		Vector<Student> v=new Vector<Student> ();
		v.add(new Student("1","Shital","Pune"));
		v.add(new Student("2","Amruta","Pune"));
		v.add(new Student("3","Mauli","Pune"));
		v.add(new Student("4","Tanuja","Palasdev"));
		v.add(new Student("5","Aakanksha","Rajuri"));
		
		//iterate using for each loop
//		for(Student s:v)
//		{
//			System.out.println(s.getId());
//			System.out.println(s.getName());
//			System.out.println(s.getAddress());
//			System.out.println("--------------------------");
//		}
		
		//iterate using Iterator
//		Iterator<Student> itr=v.iterator();
//		while(itr.hasNext())
//		{
//			Student e=itr.next();
//			System.out.println(e.getId());
//			System.out.println(e.getName());
//			System.out.println(e.getAddress());
//			System.out.println("--------------------------");
//		}
		
		//iterate using ListIterator
//		ListIterator<Student> itr=v.listIterator();
//		while(itr.hasNext())
//		{
//			Student s=itr.next();
//			System.out.println(s.getId());
//			System.out.println(s.getName());
//			System.out.println(s.getAddress());
//			System.out.println("--------------------------");
//		}
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
//		v.add(90);
//		v.add(78);
//		v.add(null);
//		v.add(null);
//		v.add(90);
//		v.add(80);
//		
		//iterate using for loop
//		for(int i=0;i<v.size();i++)
//		{
//			System.out.println(v.get(i));
//		}
		
		//iterate using for each loop
//		for(Integer i:v)
//		{
//			System.out.println(i);
//		}
		
		//iterator using iterator
//		Iterator<Integer> itr=v.iterator();
//		while(itr.hasNext())
//		{
//			System.out.println(itr.next());
//		}
		
		//iterate using ListIterator
//		ListIterator<Integer> itr=v.listIterator();
//		while(itr.hasNext())
//		{
//			System.out.println(itr.next());
//		}
		
	}

}
