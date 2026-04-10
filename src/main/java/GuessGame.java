import java.util.Scanner;

public class GuessGame {
    public static void main(String[] args) {
        // Scanner tool
       
        Scanner guess = new Scanner(System.in);
        // Print "Guess the number output"
      
        System.out.println("Guess the number: ");
        int number = guess.nextInt();
      
        // While loop goes here
        while (number != 42) {
            if (number > 42) {
                System.out.println("Too high! Try again: ");
                number = guess.nextInt();

            } else if (number < 42) {
                System.out.println("Too low! Try again: ");
                number = guess.nextInt();
            }

        }  System.out.println("Correct! You got it!");  

        
    }
}
