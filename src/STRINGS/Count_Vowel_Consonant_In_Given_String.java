package STRINGS;

public class Count_Vowel_Consonant_In_Given_String {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String str="Hello World";
	String newStr=str.toLowerCase();
	int count1=0;
	int count2=0;
		for(int i=0;i<newStr.length();i++)
		{       char ch=newStr.charAt(i);
			if(Character.isLetter(ch))
			{
				if(ch=='a' || ch=='e' || ch=='i' || ch=='o' || ch=='u')
				{
					count1 ++;
				}
				else
				{
					count2++;
				}
			}
			
		}System.out.println("number of vowel" + count1);
		System.out.println("number of consonent" + count2);
		
	}

}
