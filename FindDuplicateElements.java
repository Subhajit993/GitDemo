package CodingPractice;

import java.util.HashSet;
import java.util.Iterator;

public class FindDuplicateElements {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		//| Find Duplicate Elements           | `{1,2,2,3} → 2`  
		
		int[] arr={1,2,2,3,3,4,5,5,5,5,9};
		
		HashSet<Integer> seen= new HashSet<Integer>();
		HashSet<Integer> dublicate= new HashSet<Integer>();
		
		
		for (int digit: arr) {
			
			if (!seen.add(digit)) {
				
				dublicate.add(digit);
			}
		}
		
		for (int num : dublicate) {
			System.out.println(num);
		}
		
	}

}
