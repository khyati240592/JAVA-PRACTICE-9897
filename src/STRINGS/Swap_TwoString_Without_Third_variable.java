package STRINGS;

public class Swap_TwoString_Without_Third_variable {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String str1="Hello";
		String str2="World";
	int startIndex=	str1.length();

		System.out.println("Before swapping first string" + str1);
		System.out.println("Before swapping first string" + str2);

		 str1=str1+str2;
			
			
		str2=str1.substring(0, startIndex);
	
		str1=str1.substring(startIndex, str1.length());
	
		System.out.println("After swapping first string" + str1);
		System.out.println("After swapping first string" + str2);
		
//		str2=newString.substring(str1.substring(0), str2.substring(0));//hello
	
	}

}
