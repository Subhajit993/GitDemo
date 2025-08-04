package CodingPractice;

public class ArmstrongNumber {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		//Armstrong Number                | `153 → true`   
		
		int num=153;
		int original=num;
		int result=0;
		
		int powerdigit= String.valueOf(num).length();
		
		
		while (num!=0) {
				
			int digit=num%10;
			result= (int) (result+ Math.pow(digit,powerdigit));
			num=num/10;
			
			
		}
		
		if (result==original) {
			System.out.println("This is an Armstrong number");
		} else {
			System.out.println("This is not an Armstrong number");
		}
	}

}
