package CodingPractice;

public class PrimeNumberCheck {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		
		//Prime Number Check              | `13 → true`   
		
		int num=17;
		boolean isPrime= true;
		
		
		if (num<=1) {
		//System.out.println("This is not a prime number");
		isPrime= false;
		} else {

				for (int i = 2; i < Math.sqrt(num); i++) {
					
					if(num%i==0) {
						
					//	System.out.println("This is not a prime number");
						isPrime= false;
						break;
					}
				}
		}
		
		System.out.println(num+" isPrime? " + isPrime);
	}

}
