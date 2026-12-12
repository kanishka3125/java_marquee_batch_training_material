
package java_training;
import java.util.*;
public class adding_prefixes_hashset {
	public static void main(String[] args) {
		int [] arr = {2, 4, 6, 8, 10};
		int sum =0;
		
		Set<Integer> prefixSet = new HashSet<>();
		
		for(int num : arr) {
			sum+=num;
			prefixSet.add(sum);
		}
		System.out.println("Store Prefixes: "+prefixSet);
	}

}
