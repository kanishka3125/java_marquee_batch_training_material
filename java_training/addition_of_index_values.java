package java_training;

public class addition_of_index_values {
	public static void main(String[] args) {
		int [] sales = {10,20,30,40,50};
		int start = 1;
		int end = 4;
		int sum = 0;
		
		for(int i = start; i<end; i++) {
			sum = sum + sales[i];
			
		}
		System.out.println(sum);
		
	}

}

