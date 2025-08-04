package CodingPractice;

import java.util.Arrays;

public class AnagramCheck {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

//		RACE=CARE___TRUE
		
			String str1= "listen";
			String str2="silent";
			
			// convert into lower case and remove the space
			
			str1=str1.replaceAll("\\s", "").toLowerCase();
			str2=str2.replaceAll("\\s", "").toLowerCase();
			
			//change the string to char array
			
			char[] arr1=str1.toCharArray();
			char[] arr2=str2.toCharArray();
			
			//sort the arrays
			
			Arrays.sort(arr1);
			Arrays.sort(arr2);
			
			//check for digits
			
			if(arr1.length==arr2.length) {
				
				
				//if  digits matched then compare two char array
				if (Arrays.equals(arr1, arr2)) {
					
					System.out.println("its an Anagram");
				}
				else {
					System.out.println("its not an Anagram ");
				}
				
				
			}
			//if digits not matched then its not an anagram
			else {
				System.out.println("its not an Anagram ");
			}
			
		
	}

}
