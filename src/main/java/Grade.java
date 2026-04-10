public class Grade {
    public static void main(String[] args) {
        
        for(int i = 1; i <= 10; ++i) {

            if(i * 10 < 60) {
                System.out.println("Student " + i + " - Score " + (i * 10) + ": F");
            } else if(i * 10 >= 60 && i * 10 <= 74) {
                System.out.println("Student " + i + " - Score " + (i * 10) + ": C");
            } else if(i * 10 >= 75 && i * 10 <= 89) {
                System.out.println("Student " + i + " - Score "+ (i * 10) + ": B");
            } else {
                System.out.println("Student " + i + " - Score " + (i * 10) + ": A");
            }
                
        }

        
    }
    
}
