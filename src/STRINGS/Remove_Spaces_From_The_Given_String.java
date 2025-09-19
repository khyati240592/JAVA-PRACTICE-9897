package STRINGS;

public class Remove_Spaces_From_The_Given_String {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String str="Welcome to Java World";
		String str1=str.replaceAll("\\s+", "");
		System.out.println(str1);
	}

}
