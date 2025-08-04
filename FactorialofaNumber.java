package CodingPractice;

public class FactorialofaNumber {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

	//	Factorial of a Number           | `5! = 120` 
				
				int num=5;
				int mul=1;
				
				for (int i = num; i >0 ; i--) {
					
					mul=mul*i;
					
				}
				
				System.out.println(mul);
		
	}

}
