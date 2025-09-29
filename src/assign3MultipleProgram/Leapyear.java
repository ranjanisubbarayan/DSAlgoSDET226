package assign3MultipleProgram;

public class Leapyear {
	
	public static void main(String[] args) {
		
	
		for ( int i = 2000; i <=2100 ; i++)
			
			if ((i % 400 == 0)||(i % 4 == 0 && i % 100 != 0)){
				
				System.out.println(i + " is a leap year");
				
			} else {
				System.out.println(i + "is not a leap year");
			}
	}

}
