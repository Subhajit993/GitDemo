package CodingPractice;

public class ReverseAString {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		
		String names="Subhajit";		
		
		String[] name=names.split("");
		
		for (int i = name.length-1; i>=0 ; i--) {
			
			
			System.out.print(name[i]);
		}
	}

}
