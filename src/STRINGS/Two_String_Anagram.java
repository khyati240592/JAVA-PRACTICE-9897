package STRINGS;

import java.util.Arrays;

public class Two_String_Anagram {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String str1="listen";
		String str2="silent";
		char[] ch1=str1.toCharArray();
		char[] ch2=str2.toCharArray();
		
		
		Arrays.sort(ch1);
		Arrays.sort(ch2);

		if(Arrays.equals(ch1, ch2))
		{
			System.out.println("It is an anagram");
		}
		else
		{
			System.out.println("Not an anagram");
		}
	}

}
