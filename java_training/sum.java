package java_training;
import java.util.*;
public class sum {
	public static void main(String[] args) {
		int[] arr = {2, 4, 6, 8, 10};
		int sum=0;
		for(int num : arr) {
			sum = sum+num;
			System.out.print(sum + " ");
		}
	}

}

