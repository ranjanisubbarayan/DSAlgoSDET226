package assign3MultipleProgram;

import java.util.Scanner;

public class ConvetBinaryOctHex {
	
	
	public static void main(String[] args) {
		
		
		
		Scanner sc = new Scanner(System.in);
		
		System.out.println("enter the decimal number to be converted into Binary, Octal and Hexadecimal:");
		
		int output= sc.nextInt();
		
        String binary = Integer.toBinaryString(output);
        String octal = Integer.toOctalString(output);
        String hexadecimal = Integer.toHexString(output).toUpperCase();
		
        System.out.println("Decimal to Binary is :" + binary);
        System.out.println("Decimal to Octal is :" + octal);
        System.out.println("Decimal to hexadecimal is :" + hexadecimal);
        
        sc.close();
	}

}
