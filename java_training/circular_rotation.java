package java_training;

import java.util.Arrays;

public class circular_rotation {
	public static void main(String[] args) {
		int[] arr = {10, 20, 30, 40, 50};
		int n=2;
		
		while(n>0) {
		int last = arr[arr.length - 1];
		for(int i = arr.length-1; i>0; i--) {
			arr[i] = arr[i-1];
		}
		arr[0] = last;
		System.out.println(Arrays.toString(arr));
		n--;
	}
	}
}

