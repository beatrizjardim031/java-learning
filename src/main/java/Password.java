import java.util.Scanner; // Import scanner tool
public class Password {
    public static void main(String[] args) { // Java starts running my program from here
        Scanner scanner = new Scanner(System.in); // "Turns Scanner on"

        System.out.println("Enter password: "); // it's asking for the person to input their password 
        int password = scanner.nextInt();

        while (password != 1234){
            System.out.println("Wrong password, try again!");
            
            System.out.println("Enter password: ");
            password = scanner.nextInt();
        }  
        
        System.out.println("Access granted!");
        scanner.close();
        
    } 
}   
