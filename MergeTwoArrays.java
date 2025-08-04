package CodingPractice;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class MergeTwoArrays {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

	//	Merge Two Arrays                  | `{1,2}`, `{3,4} → {1,2,3,4}`   
		
		Integer[] arr1= {1,2,3};
		Integer[] arr2= {4,5,6};
		
		 List<Integer> mergedList = new ArrayList<>();
		    mergedList.addAll(Arrays.asList(arr1));
	        mergedList.addAll(Arrays.asList(arr2));
		
		System.out.println(mergedList);
	}

}
