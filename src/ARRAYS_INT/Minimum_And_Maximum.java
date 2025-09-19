package ARRAYS_INT;

import java.util.Arrays;

public class Minimum_And_Maximum {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		//{5,2,9,1,6,3}
		int[] intArray= {5,2,9,1,6,3};
		Arrays.sort(intArray);
		System.out.println("Min=" + intArray[0]);
		System.out.println("Max=" + intArray[intArray.length-1]);
		
		

	}

}
