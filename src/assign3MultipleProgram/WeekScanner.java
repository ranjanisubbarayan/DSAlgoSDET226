package assign3MultipleProgram;

import java.util.Scanner;


public class WeekScanner {
	
	
	public static void main(String[] args) {
		
		Scanner sc = new Scanner (System.in);
		
		System.out.println("Enter the number to display the day of the week ");
		
		   int  input = sc.nextInt();
		   
		   switch (input) {
			case 1: {
				
				System.out.println("day of the week is sunday");
				break;
			}
	        case 2: {
				
				System.out.println("day of the week is Monday");
				break;
			}
	        case 3: {
				
				System.out.println("day of the week is Tuesday");
				break;
			}
	         case 4: {
				
				System.out.println("day of the week is Wednesday");
				break;
			}
	         case 5: {
	 			
	 			System.out.println("day of the week is Thursday");
	 			break;
	 		}
	         case 6: {
	 			
	 			System.out.println("day of the week is Friday");
	 			break;
	 		}
	         case 7: {
	 			
	 			System.out.println("day of the week is Saturday");
	 			break;
	 		}
			default:
				System.out.println("please enter the input from 1 to 7");
				break;
			}
		   
		   sc.close();
	}
	
	
	

}
