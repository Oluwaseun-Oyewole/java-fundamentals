package fundamentals;
import java.util.Scanner;

public class Exceptions {
public static void main(String[] args) {
	
	  Scanner scanner = new Scanner(System.in);
	    try {
	      System.out.print("Enter the value of x: ");
	      double x = scanner.nextDouble();

	      System.out.print("Enter the value of y: ");
	      double y = scanner.nextDouble();

	      if (y == 0) {
	        throw new ArithmeticException("Cannot divide by zero");
	      }

	      double result = x / y;
	      System.out.println("The result of " + x + " divided by " + y + " is: " + result);
	    } catch (ArithmeticException e) {
	      System.out.println("Error: " + e.getMessage());
	    } catch (java.util.InputMismatchException e) {
	      System.out.println("Error: Invalid input. Please enter a number.");
	      scanner.next(); // Consume the invalid input
	    } finally {
	      scanner.close();
	    }
}
}