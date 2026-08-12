package controlStatements;

public class breakEx {

    public static void main(String[] args) {
        for (int i = 1; i <= 10; i++) {
            if (i == 8) {
                break; // Exit the loop when i is equal to 5
            }
            System.out.println("The value of i is: " + i);
        }
    }
}
