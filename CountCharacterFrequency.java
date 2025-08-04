package CodingPractice;

public class CountCharacterFrequency {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		//Count Character Frequency            | `"hello" → h=1, e=1, l=2, o=1` 
		
		String str="hello";
		int[] count=new int[256];
		
		for (int i = 0; i < str.length(); i++) {
		
			char ch= str.charAt(i);
			
			count[ch]++;
				
			}
			for (int i = 0; i < count.length; i++) {
				
				if (count[i]>0) {
					
					System.out.println((char)i + "="+ count[i]);
				}
			}
	
		
	}


}
