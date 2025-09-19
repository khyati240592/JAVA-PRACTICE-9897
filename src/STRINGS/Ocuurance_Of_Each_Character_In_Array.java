package STRINGS;

import java.util.HashMap;
import java.util.Map;

public class Ocuurance_Of_Each_Character_In_Array {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		//Learn Java Programming 
		String s1="Learn Java Programming";
		HashMap<Character,Integer> map=new HashMap<>();
		for(int i=0;i<s1.length();i++)
		{
			char ch=s1.charAt(i);
					if(!Character.isWhitespace(ch))
					{
						map.put(ch, map.getOrDefault(ch, 0)+1);
					}
		
		}
		
		for(Map.Entry<Character, Integer>  entry:map.entrySet())
		{
			System.out.println(entry.getKey() + " occurs " + entry.getValue());
		}
			
			
		

	}

}
