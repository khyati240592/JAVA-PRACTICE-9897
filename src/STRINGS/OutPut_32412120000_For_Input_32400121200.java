package STRINGS;

public class OutPut_32412120000_For_Input_32400121200 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String s1="32400121200";
		String firstString=s1.substring(0, 3);
		String remaningString=s1.substring(3);
		String removeZero="00";
		String withoutFirstZeroString=remaningString.replaceFirst(removeZero, " ").trim();
		
		String newString =firstString+withoutFirstZeroString+removeZero;
		System.out.println(newString);

	}

}
