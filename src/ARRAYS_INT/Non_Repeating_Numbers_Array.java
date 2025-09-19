package ARRAYS_INT;

import java.util.HashMap;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;

public class Non_Repeating_Numbers_Array {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		//[1,1,2,2,3,4,5,5,6,6]
		int[] intArray= {1,1,2,2,3,4,5,5,6,6};
		System.out.println(intArray);
		HashMap<Integer,Integer> map=new HashMap<>();
		
		for (int i=0;i<intArray.length;i++)
		{
			if (map.containsKey(intArray[i]))
			{
				  map.put(intArray[i], map.get(intArray[i]) + 1);
			}
			else
			{
				map.put(intArray[i], 1);
			}
		}
//		for (Integer key : map.keySet()) {
//            System.out.println(key + " occurs " + map.get(key) + " times.");
		for(Map.Entry<Integer, Integer> entry:map.entrySet())
		{
			if(entry.getValue()==1)
			{
				System.out.println(entry.getKey());
			}
		
		
	}

  }
}
