package STRINGS;

import java.util.HashSet;
import java.util.LinkedHashSet;

public class Unique_Charatcer {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String str="Java Automation";
//		String newString=str.toLowerCase();
//		newString.replaceAll("\\s+", "");
//		
//		LinkedHashSet<Character> set=new LinkedHashSet<>();
//	char[] ch=newString.toCharArray();
//	
//	for(int i=0;i<ch.length;i++)
//	{
//		set.add(ch[i]);
//	}
//	System.out.println(set);
		//it filters using the ASCII value for example for small a=97 and A =65
		boolean[] unique=new boolean[128];
		for(int i=0;i<str.length();i++)
		{
			char ch=str.charAt(i);
			if(!unique[ch])
			{
				unique[ch]=true;
				System.out.println(ch + " ");
			}
		}

	}

}
