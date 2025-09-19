package STRINGS;

import java.util.Arrays;

public class String_Manipulation {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String str="Subbu123rajj";//Subburajj ,123
		char[] ch=str.toCharArray();
		StringBuffer sb=new StringBuffer();
		StringBuffer sb1=new StringBuffer();
		for(int i=0;i<str.length();i++)
		{
			if(Character.isLetter(ch[i]))
			{
				sb.append(ch[i]);
			}
			else if(Character.isDigit(ch[i])) {
				sb1.append(ch[i]);
			}
				
		}
		System.out.println(sb);
		System.out.println(sb1);
	
		
		
	}

}
