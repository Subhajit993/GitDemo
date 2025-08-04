package CodingPractice;

public class PalindromeNumber {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		//Palindrome Number             ✅  | `121 → true`    
		
		int num=121;
		int original=num;
		int rev=0;
		
		while (num!=0) {
			
			int digit=num%10;
			rev=rev*10+digit;
			num=num/10;
			
		}
		
		if (rev==original) {
			
			System.out.println("This is a palindrom number");
		}
		else {
			System.out.println("This is not a palindrom number");
		}
	}

}
