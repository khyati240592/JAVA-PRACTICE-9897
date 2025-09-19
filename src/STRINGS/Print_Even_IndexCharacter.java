package STRINGS;

public class Print_Even_IndexCharacter {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String str="Automation";
		
		for(int i=2;i<str.length();i++)
		{
			
		
			if(i%2==0)
			{
				System.out.println(str.charAt(i));
			}
		}

	}

}
