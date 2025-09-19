package ARRAYS_INT;

import java.util.ArrayList;

public class FIRST_LAST_ELEMENT_ARRAYLIST {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		ArrayList<Integer> arrayList=new ArrayList<>();
		arrayList.add(5);
		arrayList.add(2);
		arrayList.add(9);
		arrayList.add(1);
		arrayList.add(6);
		arrayList.add(2);
		arrayList.add(8);
		
		if(arrayList.isEmpty())
		{
			System.out.println("Wrong Input");
		}
		else
		{
			System.out.println(arrayList.get(0));
			System.out.println(arrayList.get(arrayList.size()-1));
			
		}
		}
		
	}


