package STRINGS;import java.util.Arrays;

public class Output_a2b2c3d2_Input_aabbcccdd {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String str="aabbcccdd";
		StringBuilder sb=new StringBuilder ();
		int count=1;
		for(int i=0;i<str.length();i++)
		{
			if(i+1<str.length() && str.charAt(i)==str.charAt(i+1))
			{
				count++;
			}
			else
			{
				sb.append(str.charAt(i)).append(count);
				count=1;
			}
			
		

	}System.out.println(sb);

}}
