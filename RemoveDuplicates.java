package CodingPractice;

public class RemoveDuplicates {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		// Remove Duplicates                    | `"aabbcc" → "abc"` 
		
		String str="aabbcc";
		String result="";
		
		for (int i = 0; i < str.length(); i++) {
			
			char ch=str.charAt(i);
			
			if (result.indexOf(ch)==-1) {
				
				result+= ch;
			}
			
		
		
	}
		System.out.println(result);
}

}