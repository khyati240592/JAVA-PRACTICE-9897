package ARRAYS_INT;

import java.util.ArrayList;
import java.util.Arrays;

public class COMMON_ELEMENT_BTW_TWO_ARRAY {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Integer[] array1= {1,2,3,5,8};
		Integer[] array2= {2,3,4,8};
		
		ArrayList<Integer>  arr1=new ArrayList<Integer>(Arrays.asList(array1));
		ArrayList<Integer>  arr2=new ArrayList<Integer>(Arrays.asList(array2));
		
		arr1.retainAll(arr2);
		System.out.println(arr1);
  
	}

}
