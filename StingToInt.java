package CodingPractice;

public class StingToInt {

public static void main(String[] args) {

    // Input string that contains both digits and characters
    String str = "1h3k4u5i3k#e%8&j9j3*";

    // Add a dummy character at the end
    str = str + " ";
    str=str+" ";
    // This will hold the current number being built from digits
    String strno = "";

    // This will hold the total sum of all numbers found
    int sum = 0;

    // Loop through each character in the string
    for (int i = 0; i < str.length(); i++) {

        // Get the character at current position
        char ch = str.charAt(i);

        // ✅ Step 1: Check if the character is a digit
        if (Character.isDigit(ch)) {
            // If it's a digit, add it to strno
            // This builds the number digit-by-digit (e.g., "1", then "13" if next is digit again)
            strno = strno + ch;
        } 
        // ❌ Step 2: If it's not a digit (it's a letter or symbol)
        else {
            // Only try to parse and add to sum if strno is not empty
            if (!strno.isEmpty()) {
                // Convert strno to an integer
                sum = sum + Integer.parseInt(strno);
                
                
                // Reset strno for the next number sequence
                strno = "";
            }
        }
    }

    // ✅ Step 3: After loop ends, check if there's a number left to add
    // This happens if the string ends with a digit (like the final '3' in your case)
	/*
	 * if (!strno.isEmpty()) { sum = sum + Integer.parseInt(strno); }
	 */

    // ✅ Step 4: Print the result
    System.out.println("Sum of all numbers: " + sum);
}
}