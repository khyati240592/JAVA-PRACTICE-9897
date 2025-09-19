package STRINGS;

public class Print_Each_Letter_Twice_Of_The_Given_String {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String str="Hello";
		
		StringBuilder sb=new StringBuilder();
		for(int i=0;i<str.length();i++)
		{
			char ch=str.charAt(i);
			sb.append(ch).append(ch);
		}System.out.println(sb.toString());

	}

}
