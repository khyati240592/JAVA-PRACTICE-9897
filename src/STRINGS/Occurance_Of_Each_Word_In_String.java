package STRINGS;

import java.util.HashMap;
import java.util.Map;
import java.util.Map.Entry;

public class Occurance_Of_Each_Word_In_String {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String str="Test Automation Java Automation";
		String[] words=str.split(" ");
		HashMap<String,Integer> map= new HashMap<>();
		for(String word:words)
		{
			map.put(word, map.getOrDefault(word, 0)+1);
		}
		for(Entry<String, Integer> entry:map.entrySet())
		{
			System.out.println("occurance of the " +entry.getKey() + " is " + entry.getValue());
		}

	}

}
