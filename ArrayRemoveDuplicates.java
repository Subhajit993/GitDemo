package CodingPractice;

import java.util.HashSet;

public class ArrayRemoveDuplicates {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		// Remove Duplicates                 | `{1,1,2,3} → {1,2,3}` 
		 
		 int[] arr= {1,1,1,2,3,5,5,5,5,5};
		 
		 HashSet<Integer> unique= new HashSet<Integer>();
		 
		 for (int digit : arr) {
			
			unique.add(digit);
		}
		 System.out.println(unique);
	}

}
