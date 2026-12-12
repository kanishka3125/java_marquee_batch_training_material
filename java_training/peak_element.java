package java_training;

public class peak_element {
	public static void main(String[] args) {
		int[] arr = {10,20,30,60,50,40};
		for( int i=1; i<arr.length; i++) {
			if(arr[i]>arr[i-1]&&arr[i]>arr[i+1]) {
				System.out.println("peak: "+arr[i]);
			}
		}
	}

}


