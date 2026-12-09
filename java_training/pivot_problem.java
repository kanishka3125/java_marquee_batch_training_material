package java_training;

public class pivot_problem {
	public static void main(String[] args) {
		int [] arr = {1,7,3,6,5,6}
;
		long total = 0;
		long leftsum=0;
		
		for(int value:arr) {
			total = total+value;
			}
		int pivot = -1;
		for(int i =0; i<arr.length; i++) {
			long rightsum = total - leftsum - arr[i];
			if(leftsum == rightsum) {
				pivot = i;
				break;
			}
			leftsum = leftsum + arr[i];
		}
		System.out.println("Pivot index: "+ pivot);
		
	}
	
}
