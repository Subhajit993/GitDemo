package CodingPractice;

public class SumofAllElements {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		//Sum of All Elements               | `{1,2,3} → 6`    
		
		int[] arr= {1,2,3};
		int sum=0;
		for(int i=0;i<arr.length;i++) {
			
			sum=sum+arr[i];
		}
		
		System.out.println(sum);
	}

}
