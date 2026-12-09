package java_training;

public class subarray {
	public static void main(String[] args) {
		int [] sales = {100, 200, 300, 400, 500};
		int n = sales.length;
		for(int i = 0; i<n; i++) {
			for(int j = i; j<n; j++) {
				for(int k = i; k<j; k++) {
					System.out.print(sales[k]+ " ");
				}
				System.out.println(); // move to new line after printing each sub array 
			}
		}
		
	}
	
}