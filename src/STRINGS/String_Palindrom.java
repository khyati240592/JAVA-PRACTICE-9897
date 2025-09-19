package STRINGS;

public class String_Palindrom {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String str="madam";
		
		StringBuilder sb=new StringBuilder(str);
		StringBuilder sbNew=sb.reverse();
		String str1=sbNew.toString();

		if (str.equalsIgnoreCase(str1))
		{
			System.out.println("It is a palindrom");
		}
		else
		{
			System.out.println("It is not a palindrom");
		}
	}

}
