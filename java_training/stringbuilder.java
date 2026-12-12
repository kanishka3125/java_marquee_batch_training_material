package java_training;
import java.util.*;

public class stringbuilder {
	public static void main(String[] args) {
		StringBuilder sb = new StringBuilder("SRM Chennai");
		System.out.println("Original: "+ sb);
		// 1. Delete: removes characters from index 3 up to (not including) 11
		sb.delete(3, 11); 
		System.out.println("After delete: " + sb); // Output: SRM

		// Append again to demonstrate update
		sb.append(" University"); // Now "SRM University"

		
		// 2. Update a range of characters: replace(start, end, newString)
		sb.replace(4, 14, "Chennai"); 
		System.out.println("After replace: " + sb); // Output: SRM Chennai

		// 3. Update a single character: setCharAt(index, newChar)
		sb.setCharAt(0, 's');
		System.out.println("After setCharAt: " + sb); // Output: sRM Chennai
	}
}
