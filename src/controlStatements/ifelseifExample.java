package controlStatements;

import java.util.Scanner;

public class ifelseifExample {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        System.out.println("Enter city name: ");
        String city = sc.nextLine();

        if (city.equals("Pune")) {
            System.out.println("City is Pune");
        } else if (city.equals("Mumbai")) {
            System.out.println("City is Mumbai");
        } else if (city.equals("Nagpur")) {
            System.out.println("City is Nagpur");
        } else {
            System.out.println("City is not Pune, Mumbai or Nagpur");
        }
    }
}
