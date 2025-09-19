package ARRAYS_INT;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;

public class Remove_Duplicate_From_Array {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		//5,2,9,1,6,2,5
		Integer[] arr= {5,2,9,1,6,2,5};
		ArrayList<Integer> newArray=new ArrayList<Integer>(Arrays.asList(arr));
		HashSet<Integer> newSet=new HashSet<Integer>(newArray);
		System.out.println(newSet);
		
		

	}

}
