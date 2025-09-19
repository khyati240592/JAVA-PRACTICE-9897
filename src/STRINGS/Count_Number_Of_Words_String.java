package STRINGS;

public class Count_Number_Of_Words_String {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String str="Welcome To Java World";
		String[] words=str.split(" ");
		int count=words.length;
		System.out.println("Number of words " + count);
	}

}
