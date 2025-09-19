package ARRAYS_INT;

public class Largest_Smallest_From_An_Array {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int[] intArray= {5,2,9,1,6,3};
		int smallest =intArray[0];
		int largest=intArray[0];
		
		for(int i:intArray)
		{

			if(i<smallest)
			{
				smallest=i;
			}
		if(i>largest)
		{
			largest=i;
		}
		}
		
		System.out.println("largest is" + largest + " and smallest is " + smallest );
	}

}
