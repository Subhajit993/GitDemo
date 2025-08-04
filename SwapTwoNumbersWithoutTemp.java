package CodingPractice;

public class SwapTwoNumbersWithoutTemp {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		//| Swap Two Numbers (without temp) | `a=5, b=3 → a=3, b=5` 
		
		int a=5,b=3;
		
		 a=a+b;	//a=8
		 b=a-b;	//b=5
		 a=a-b;	//a=3
				 
				 System.out.println("a= " + a +" b= "+b);
		
	}

}
