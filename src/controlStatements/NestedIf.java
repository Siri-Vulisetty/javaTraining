package controlStatements;

public class NestedIf {
    public static void main(String[] args) {
        int age = 30;

        String state="Tamil Nadu";

        if(age >= 18) {
            System.out.println("You are eligible to vote.");

            if(state.equals("Telangana")) {
                System.out.println("Display Telangana Assembly Candidates.");
            } else if(state.equals("Andhra Pradesh")) {
                System.out.println("Display AP Assembly Candidates.");
            }
            else{
                System.out.println("Your state is not recognized.");
            }
        } else {
            System.out.println("You are not eligible to vote.");
        }
    }
}
