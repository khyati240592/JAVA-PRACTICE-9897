package ARRAYS_INT;

public class Sum_Of_Only_Interger_From_Mixed_Array_OftypeString {
	public static void main(String[] args) {
		int sum=0;
		//5,2,9,6,1,a,#,3
		String[] mixedArray= {"5","2","9","6","1","a","#","3"};
	
		for(String arr:mixedArray)
		{
			try {
				int i=Integer.parseInt(arr);
			sum+=i;
			
			}
			catch(NumberFormatException e)
			{
				//ignore the exception if it is not an integer because if we try to write the program withput the try catch block it will through the error
			}
			
			
			
		}
		System.out.println(sum);
		
	}

}
