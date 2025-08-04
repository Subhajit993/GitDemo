package CodingPractice;

public class FindDublicateChar {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		//Find Duplicate Characters            | `"programming" → g, r, m`  
		
		String st="programming";
		String dublicate="";
		
		for (int i = 0; i < st.length(); i++) {
			
			char ch=st.charAt(i);
			
			if(st.indexOf(ch)!=i && dublicate.indexOf(ch)==-1) {
				
				dublicate += ch;
			}
			
		}
		
		System.out.println(dublicate);
	}

}
