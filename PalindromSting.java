package CodingPractice;

import java.util.Scanner;

public class PalindromSting {
	
	public boolean intpalindrom() {
		
		Scanner input= new Scanner(System.in);
		System.out.println("Enter the Integer");
		int num=input.nextInt();
		input.close();
		
		// Handle neg value
		
		if (num<0) {
			
			return false;
		}
		
		// Handle single digits
		
		if (num>=0 && num<10) {
			
			return true;
		}
			
		int i= num;
		int revnum=0;
		//while(i>0)
		for (int i = ; i < array.length; i++) {
			
		}
		return false;
		}
	
		
		
	

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		String st="noon", rev="";
		
	//	String[] split=st.split("");
		
		for (int i= st.length()-1; i >=0 ; i--) {
			
			//System.out.print(split[i]);
			
			rev=rev+st.charAt(i);
			
		}
		if (st.equals(rev)) {
			System.out.println("It is a palindrom");
		} else {
			System.out.println("It is not a palindrom");
		}
	}

}
