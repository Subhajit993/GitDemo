package CodingPractice;

public class UpercaseLowerCase {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		String name="Subhajit";
		
		String[] word=name.split("");
		
		for (int i = 0; i < word.length; i++) {
		if(i%2==0) {
			
			System.out.print(word[i].toUpperCase());
		}
		else {
			System.out.print(word[i].toLowerCase());
		}
	}
	}

}
