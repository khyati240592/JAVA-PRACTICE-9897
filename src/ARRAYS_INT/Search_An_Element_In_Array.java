package ARRAYS_INT;

public class Search_An_Element_In_Array {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		//5,2,9,1,6,3
		int[] arr= {5,2,9,1,6,3};
		int target=6;
		int i=0;
		for ( i=0;i<arr.length;i++)
		{
			if(arr[i]==target)
			{
				break;
			}
		
//			count++;
		}
		System.out.print("the postion of " + target + " is at " + i );

	}

}
