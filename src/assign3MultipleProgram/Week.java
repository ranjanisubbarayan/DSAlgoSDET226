package assign3MultipleProgram; //using for loop

public class Week {
	
	//int i;

	public static void main(String[] args) {
		
		for(int i=1; i<=7;i++)
		{
			switch (i) {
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
		}

		
		
		
	}
}
