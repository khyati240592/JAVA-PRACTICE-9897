package STRINGS;

public class Permutation_Of_String {
    public static void main(String[] args) {
        String input = "ABC";

//        for (int i = 0; i < input.length(); i++) {
//            char ch1 = input.charAt(i);
//            String rem1 = input.substring(0, i) + input.substring(i + 1);
////            System.out.println(rem1);
//
//            for (int j = 0; j < rem1.length(); j++) {
//                char ch2 = rem1.charAt(j);
//                String rem2 = rem1.substring(0, j) + rem1.substring(j + 1);
////                System.out.println(rem2);
//
//                for (int k = 0; k < rem2.length(); k++) {
//                    char ch3 = rem2.charAt(k);
////                    System.out.println(ch3);
//                    System.out.println("" + ch1 + ch2 + ch3);
//                }
//            }
//        }
        //get the first character 
       //get the rest of the strings 
        //decalre a nnested for loop and iterate over the remaning string 
        //from that get the first character of the string 
        //store the rest of the string 
        //declare another nested for loop and get the last character and concatenate 
        
        for(int i=0;i<input.length();i++)
        {
        	char ch1=input.charAt(i);
        	String rem1=input.substring(0, i)+input.substring(i+1);
        	
        	for(int j=0;j<rem1.length();j++)
        	{
        		char ch2=rem1.charAt(j);
        		String rem2=rem1.substring(0, j)+rem1.substring(j+1);
        		
        		
        		for(int k=0;k<rem2.length();k++)
        		{
        			char ch3=rem2.charAt(k);
        					System.out.println(" " + ch1 + ch2 + ch3);
        		}
        		
        		
        		
        		
        		
        		
        		
        		
        		
        		
        		
        	}
        }
    }
}
