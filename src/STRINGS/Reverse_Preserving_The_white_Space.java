package STRINGS;

public class Reverse_Preserving_The_white_Space {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String str="Java is a Programming language";
		
		String[] words=str.split(" ");
		
		
		
		for(String word:words)
		{
			StringBuilder sb=new StringBuilder(word);
			sb.reverse();
			sb.append(" ");
			System.out.print(sb.toString());
		}


	}

}
