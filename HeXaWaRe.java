package CodingPractice;

public class HeXaWaRe {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		name();
	}

		public static void name() {
			
		
		String input=" HeXaWaRe";
		
		char[] Arr1=input.toCharArray();
		
		for (int i = 0; i < Arr1.length; i++) {
			
			if(i%2==0) {
	
				
				System.out.print(Character.toUpperCase(Arr1[i]));
			}
			else {
				
				System.out.print(Character.toLowerCase(Arr1[i]));
			}
		}
		}


}

