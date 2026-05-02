package com.Map;

import java.util.HashMap;
import java.util.Map;
import java.util.Set;

public class HashMapDemo {
	
	public static void main(String [] args) {
		
		HashMap<String, String> map=new HashMap<String, String>();
		map.put("Shital","Java Developer");
		map.put("Aakanksha", "UI Developer");
		map.put("Mauli", "SQL Developer");
		map.put("Ram", "Gaming Developer");
		map.put("Ramchadra", null);
		map.put("Shreya", null);
		map.put(null, "Python Developer");
		
    //Methods in HashMap
//		System.out.println(map.keySet());
//		System.out.println(map.values());
//		map.clear();
//		System.out.println(map.isEmpty());
//		System.out.println(map.get("Shital"));
//		System.out.println(map.containsKey("Ram"));
//		System.out.println(map.containsValue("Java Developer"));
//		System.out.println(map.remove("Shital"));
//		System.out.println(map.replace("Shital", "UI Developer"));
//		System.out.println(map.size());
		
		Set<Map.Entry<String, String>> s=map.entrySet();
		
		for(Map.Entry<String, String> p:s)
		{
			System.out.println(p.getKey()+" : "+p.getValue());
		}
		
	}

}
