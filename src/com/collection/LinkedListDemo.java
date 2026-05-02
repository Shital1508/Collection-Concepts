package com.collection;
import java.util.LinkedList;
import java.util.Iterator;
import java.util.ListIterator;

public class LinkedListDemo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		LinkedList<Integer> list=new LinkedList<Integer> ();
		list.add(89);
		list.add(90);
		list.add(null);
		list.add(null);
		list.add(90);
		
		//Methods in linkedlist
//		System.out.println(list.get(1));
//		System.out.println(list.size());
//		list.clear();
//		System.out.println(list.isEmpty());
//		System.out.println(list.contains(900));
//		System.out.println(list.indexOf(90));
//		System.out.println(list.lastIndexOf(90));
//		list.remove(4);
//		System.out.println(list);
//		list.set(0, 78);
//		System.out.println(list);
		

//		//iterate using for loop
//		for(int i=0;i<list.size();i++)
//		{
//			System.out.println(list.get(i));
//		}
		
//		//iterate using for each loop
//		for(Integer l:list)
//		{
//			System.out.println(l);
//		}
		
		//iterate using Iterator
//		Iterator<Integer> itr=list.iterator();
//		while(itr.hasNext())
//		{
//			System.out.println(itr.next());
//		}
		
		//iterate using listIterator
//		ListIterator<Integer> itr=list.listIterator();
//		while(itr.hasNext())
//		{
//			System.out.println(itr.next());
//		}
	}

}
