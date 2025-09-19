package ARRAYS_INT;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

public class Remove_Duplicate_From_The_ArrayList {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		ArrayList<Integer> arrayList=new ArrayList<>();
		arrayList.add(5);
		arrayList.add(2);
		arrayList.add(9);
		arrayList.add(1);
		arrayList.add(6);
		arrayList.add(2);
		arrayList.add(5);
		
		Set<Integer> newSet=new HashSet<>();
		//Method 1
//		Set<Integer> newSet=new HashSet<>(arrayList);
		
		//Method 2
//		Iterator<Integer> n=arrayList.iterator();
//			while(n.hasNext())
//		{
//			Integer element=n.next();
//			newSet.add(element);
//		}
		
		//Method 3
		for(int i=0;i<arrayList.size();i++)
		{
		newSet.add(arrayList.get(i));
		}
		System.out.println(newSet);
		
	}

}
