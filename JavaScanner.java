import java.util.Scanner;

public class JavaScanner {
    public static void main(){
        Scanner scanner = new Scanner(System.in);

        // System.err.print("What is your name?");
        // String customerName = scanner.nextLine();
        // System.err.print("What coffee would you like ?");   
        // String coffee = scanner.nextLine();

        // System.err.println("Your name is "+customerName+" and your coffee order is "+coffee);

        String userName= scanner.next();
        int age = scanner.nextInt();

        // Print the message using the user's name and age.
        System.out.print("Hello, I am "+userName+"!"+" I am "+ age+ " years old.");

        // four words output 
        // String word1 = scanner.next();
        // String word2 = scanner.next();
        // String word3 = scanner.next();
        // String word4 = scanner.next();

        // System.err.println(word1);
        // System.err.println(word2);        
        // System.err.println(word3);        
        // System.err.println(word4);
        scanner.close();

    }
    
}
