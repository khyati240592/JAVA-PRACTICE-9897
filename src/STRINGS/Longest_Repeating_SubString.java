package STRINGS;

import java.util.HashSet;

public class Longest_Repeating_SubString {

    public static void main(String[] args) {
        String str = "abcabcbb";
        int start=0;
        int end=0;
        int maxLength=0;
        int maxStart=0;
        HashSet<Character> hs=new HashSet<>();
        while(end<str.length())
        {
        	char ch=str.charAt(end);
        	if(!hs.contains(ch))
        	{
        		hs.add(ch);
        		if(end-start+1>maxLength)
        		{
        			maxLength=end-start+1;
        			maxStart=start;
        			
        		}
        		end++;
        	}else
        	{
        		hs.remove(ch);
        		start++;
        	}
        }
        System.out.println(maxLength);
        System.out.println(str.substring(maxStart,maxStart+maxLength));
        
    }
}
;