package STRINGS;

public class Reverse_Each_Word_Of_String {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String s="Java is a Programming langugage";
		String[] s1 = s.split("\\s+");  
		for(String ch:s1)
		{
			String newCh= "";
			String ch1=ch;
			
			 for(int i=ch1.length()-1;i>=0;i--)
			 {
				 newCh+=ch1.charAt(i);
			 }
			 System.out.println(newCh + " ");
		}
		//Method 2
//		for(String ch:s1)
//		{
//			StringBuffer sb=new StringBuffer(ch);
//			System.out.println(sb.reverse());
//			System.out.print(" ");
//		}
		
		//method 3 
//		String reverseString="";
//		for(int i=0;i<words.length;i++)
//		{
//			String word=words[i];
//			String tempReverse="";
//			char ch;
//			for(int j=0;j<word.length();j++)
//			{
//				ch=word.charAt(j);
//				tempReverse=ch+tempReverse;
//			}
//			reverseString=reverseString+ tempReverse + " ";
//			
//			
//		}
//		System.out.println(reverseString);
//				
	}

}
