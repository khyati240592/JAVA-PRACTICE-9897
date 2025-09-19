package ARRAYS_INT;

public class Count_Odd_And_Even_Numbers {
//A odd number is one which is divisible by 2 
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		//{1,2,3,4,5,6,7,8,9}
		int[] num={1,2,3,4,5,6,7,8,9};
		int count =0;
		for (int i=0;i<num.length;i++)
		{
			if(  num[i]%2!=0)
			{
				System.out.println(num[i] + "is a odd number");
				count++;
				
			}
			else
			{
				System.out.println(num[i] + "is an even number");
			}
		}
		System.out.println("Count of odd number is" + count + " and count of even number is" + (num.length-count));
				
	}

}
