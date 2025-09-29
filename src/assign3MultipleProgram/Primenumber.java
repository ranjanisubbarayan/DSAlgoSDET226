package assign3MultipleProgram; // need to work on this - 

public class Primenumber {

	
	
	public static void main(String[] args) {
		
		int n = 2;
		
		for (int i =2 ; i<= 100 ; i++)
		{
			if (n> 1 && n % i!=0)
			{
				System.out.println(n + " is a prime number");
				
			}
			else {
				System.out.println(n + " is not a prime number");
			}
			
			n++;
		}
			
	}
}
