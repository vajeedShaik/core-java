package com.collections.map;

import java.util.HashMap;
import java.util.Map;

public class Testdemo1 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
    Map<Integer,String> map = new HashMap<>();
    map.put(101,"vajeed");
    map.put(102, "wazid");
    map.put(103, "wazid");
    map.put(104, "wazid");
    
    System.out.println("The final hashmap is : " + map);
    System.out.println(map.get(101));
    System.out.println(map.get(104));
    System.out.println(map.get(105));
    System.out.println(map.containsKey(101));
    System.out.println(map.containsValue("Rahul"));
    System.out.println(map.containsKey(105));
    map.remove(104);
    
    System.out.println(map);
	}

}
