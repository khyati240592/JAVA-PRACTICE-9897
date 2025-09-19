package STRINGS;

public class Output_abcde_ABCDE_Input_aBACbcEDed {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String str="aBACbcEDed";
		StringBuilder sb1=new StringBuilder();
		StringBuilder sb2=new StringBuilder();
		
		char[] ch=str.toCharArray();
		for(int i=0;i<str.length();i++)
		{
			if(Character.isLowerCase(ch[i]))
			{
				sb1.append(ch[i]);
			}
			else
			{
				sb2.append(ch[i]);
			}
		}
		System.out.println(sb1);
		System.out.println(sb2);


	}

}
