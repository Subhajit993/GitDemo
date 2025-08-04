package CodingPractice;

import java.util.HashMap;

public class CountCharacterFrequencyusingHashMap {

	public static void getdata(String name) {
		
		name=name.toLowerCase();
		
		HashMap<Character,Integer>  charMap= new HashMap<Character,Integer>();
		
		char[] chs= name.toCharArray();
		
		for (char ch : chs) {
			
			if(Character.is)
			if (charMap.containsKey(ch)) {
				charMap.put(ch, charMap.get(ch)+1);
			}
			else {
				
				charMap.put(ch, 1);
				
			}
			
			
		}
		System.out.println(name+ " "+ charMap);
	}
	
	
	public static void main(String[] args) {
		// TODO Auto-generated method stub

		
		getdata("Testing");
	}

}
