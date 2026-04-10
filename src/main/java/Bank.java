public class Bank {
    public static void main(String[] args){
        // create a variable that represents the balance
        int i = 100;

        // while loop goes here
        while (i >= 0){
            // it should print Balance: $100 and keep subtracting 10 until is $0
            System.out.println(String.format("Balance: $%d", i));
            //subtracts 4 every time the loop runs
            i -= 10;
        }
    }
    
}
