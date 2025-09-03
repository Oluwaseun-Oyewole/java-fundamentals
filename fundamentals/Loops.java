package fundamentals;

import java.util.Scanner;

public class Loops {

	public static void main(String[] args) {
		Scanner  scanner = new Scanner(System.in);
		// String name = "";

		// // while loop
		// while(name.isBlank()) {
		// 	System.out.print("Enter your name");
		// 	name = scanner.nextLine();		
		// }
		// System.out.print("Hello "+name);
		// scanner.close();
		
		
		// nested loop structure 
		int rows; 
		int cols;
		
		String symbol;
		
		System.out.print("Enter the number of rows: ");
		rows = scanner.nextInt();
		
		
		System.out.print("Enter the number of columns: ");
		cols = scanner.nextInt();
		
		System.out.print("Enter the symbol to use: ");
		symbol = scanner.next();
		
		
		for(int row=1; row<=rows; row++) {
			System.out.println();
			for(int col=1; col<=cols; col++) {
				System.out.print(symbol);
			}
			
		}
		
	}

}
