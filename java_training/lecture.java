package java_training;

public class lecture {
	 // instance variable
	void add(int a, int b) {
		int sum = a+b;
		System.out.println("Addition: "+sum);
		}
	void subtract(int a, int b) {
		int diff = a-b;
		System.out.println("Subtraction: "+diff);
	}
	void multiply(int a, int b) {
		int mul = a*b;
		System.out.println("Multiply: "+mul);
	}
	void division(int a, int b) {
		float div = a/b;
		System.out.println("Division: "+div);
	}
	
	public static void main(String[] args) {
		lecture calc = new lecture();
		calc.add(20,5);
		calc.subtract(20,5);
		calc.multiply(20,5);
		calc.division(20,5);
		
	}
	
}

