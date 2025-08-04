package CodingPractice;

public class FindMaxAndMin {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		// | Find Max and Min                  | `max = 100, min = 1` 
		
		int[] arr= {1,2,5,10,30,50,99,100};
		int max=arr[0];
		int min=arr[0];
		for (int i = 0; i < arr.length; i++) {
			
			
				if (arr[i]>max) {
					
					max=arr[i];
				}	
					
					if (arr[i]<min) {
					
						min=arr[i];
					}
			
				
				
			
			
		}
		System.out.println(" max = "+max);
		System.out.println(" min = "+min);
	}

}
