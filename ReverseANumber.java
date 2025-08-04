package CodingPractice;

public class ReverseANumber {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

	//	Reverse a Number                | `123 → 321`    
		
		int num=123;
		int rev=0;
		
		while (num!=0) {
			
			int digit=num%10;	//123 % 10=3 fatching the last digit 
			rev= rev*10+digit;		//rev= 0*10+3=3 adding the last digit from biginning in the rev int variable
			num=num/10;			//num=123/10=12 removing the last digit
		}
		
		System.out.println(rev);
	}

}
