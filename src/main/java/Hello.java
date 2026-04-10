import java.util.Scanner;

public class Hello {
    public static void main(String[] args) {
    Scanner scanner = new Scanner(System.in);

    System.out.println("What is your name?");
    String name = scanner.nextLine();

    System.out.println("How old are you?");
    int age = scanner.nextInt();

    System.out.println("Nice to meet you " + name + "! You are " + age + " years old!");
    }
}


