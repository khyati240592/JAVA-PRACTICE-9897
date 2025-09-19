package ARRAYS_INT;

import java.util.Arrays;

public class Sort_An_Array_Without_InBuilt {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		//5,2,9,1,6
		
	int[] arr= {5,2,9,1,6};
	
	for(int i=0;i<arr.length;i++)
	{
		int minIndex=i;
		for(int j=i+1;j<arr.length;j++)
		{
			if(arr[j]<arr[minIndex])
			{
				minIndex=j;
			}
		}
		int temp=arr[i];
		arr[i]=arr[minIndex];
		arr[minIndex]=temp;
		
		
	}
	
	System.out.println(Arrays.toString(arr));
	
	

	}

}
