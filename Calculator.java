class Calculator{
	public static void main(String args[]){
		
		int a=3;
		int b=4;
		int c=5;
		int d=7;
		int e=8;
		
		int multiply1 = multiply(a, b);
		int multiply2 = multiply(c, d);
		int sum1 = add(multiply1, multiply2);
		int result1 = square(sum1);
		
		int sum2 = add(b ,d);
		int sum3 = add(e ,a);
		int square1 = square(sum2);
		int square2 = square(sum3);
		int result2 = add(square1, square2);
		
		System.out.println("Result of (3 * 4 + 5 * 7)²    : " + result1);
		System.out.println("Result of (4 + 7)² + (8 + 3)² : " + result2);
		
	}
	
	public static int add(int a, int b){
		return a+b;
	}
	
	public static int multiply(int a,int b){
		return a*b;
	}
	
	public static int square(int a){
		return a*a;
	}
	
}
