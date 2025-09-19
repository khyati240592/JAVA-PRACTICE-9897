package ARRAYS_INT;

public class Missing_Number_From_An_Array {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int[] a= {1,2,3,4,6};
	
		int n=a.length+1;
		int arrayTotalSum=n*(n+1)/2;//
		int arraySum=0;
		for(int i:a)
		{
			arraySum+=i;
		}
		
		int missingNumber=arrayTotalSum-arraySum;
		System.out.println(missingNumber);

	}

}
