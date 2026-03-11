package NewPackage;

import java.util.HashMap;

public class HashMapBasics {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		
		HashMap<Integer, String> map = new HashMap<Integer, String>();
		map.put(1, "apple");
		map.put(3, "banana");
		map.put(2, "guava");
		map.put(1, "mango"); // hashmap replaces the value
		
	    System.out.println("printing value : " +map.get(1)); // print the value using get method and pass key 
	    //Before remove
	    for(Integer k : map.keySet()) //keySet() allow to iterate through all the keys in the map
	    {
	    	System.out.println("key is " +k+ " and value " + map.get(k));
	    }
	    
	    map.remove(2);
	    System.out.println("-----------------------------");
	    
	    //after remove
	    for(Integer k : map.keySet()) //keySet() allow to iterate through all the keys in the map
	    {
	    	System.out.println("key is " +k+ " and value " + map.get(k));
	    }
	    
	    //Checkingexistance of value and key
	    System.out.println("-----------------------------");
	    System.out.println("Check existance of key " + map.containsKey(2));
	    System.out.println("Check existance of value " + map.containsValue("guava"));
	    
	    
	}

}
