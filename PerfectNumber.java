package CodingPractice;

public class PerfectNumber {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

	//	6 divisible by= 1+2+3=6 is a perfect no
		int n=6,sum=0;
		
		for (int i = 1; i <= n/2; i++) {
			if (n%i==0) {
				
				sum=sum+i;		
			}
			
		}
		
			if (n==sum) {
				System.out.println("Its a perfect number");
			}
				else {
					System.out.println("Its not a perfect number");
				}
			}
		}
	

