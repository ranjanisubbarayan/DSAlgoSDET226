package assign3MultipleProgram;

import java.util.Scanner;

public class Factors {
	

	public static void main(String[] args) {
		
		int totalnumberoffactor = 0;
		
		Scanner sc = new Scanner (System.in);
		
		System.out.println("enter the number: ");
		
		int input = sc.nextInt();
		
		for (int i= 1; i<=input;i++)
		{
			if (input % i ==0) {
				System.out.println(i);
				totalnumberoffactor++;
			}
		}
		
		System.out.println("Total number of factors are: " + totalnumberoffactor);
		sc.close();
	}
}
