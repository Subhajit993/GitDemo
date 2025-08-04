package CodingPractice;

public class SumofDigits {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		//| Sum of Digits                   | `1234 → 10`           
		
		int num=1234;
		int sum=0;
		
		while (num!=0) {
			
			int digit=num%10;
			sum=sum+digit;
			num=num/10;
		}
		
		System.out.println(sum);
	}

}
