package STRINGS;

public class Duplicate_Character_In_String {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String s1="Learn Java Programming";
		char[] ch=s1.toCharArray();
		for(int i=0;i<s1.length();i++)
		{
			if(s1.indexOf(ch[i])==s1.lastIndexOf(ch[i]))
			{
				System.out.println("Non repeating character: " + ch[i]);
			}
			else
			{
				System.out.println("Repeating charatcer: " + ch[i]);
			}
		}

	}
	//Revisit to print the count of occurance of each character 

}
