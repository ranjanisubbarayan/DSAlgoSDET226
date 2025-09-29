package assign3MultipleProgram;

public class FibonacciSeries {
	

	public static void main(String[] args) {
		int a = 0;
		int b = 1;
		int output;
		
		
		
		for (int i = 1; i<=40 ; i++)
		{
			System.out.println(a);
			
			output = a+b;
			a = b;
			b= output;
			
			
		}
		
	}
	
	
}
