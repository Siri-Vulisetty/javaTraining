package methods;

public class methodsEx {

    //method with no return type and no parameters

    void displayMessage() {
        System.out.println("Hello, this is a method with no return type and no parameters.");
    }

    //method with return type and no parameters

    int addNumbers() {
        int a = 10;
        int b = 20;
        return a + b;
    }

    //method without return type and with parameters

    void multiplyNumbers(int a, int b) {
        System.out.println("The product of " + a + " and " + b + " is: " + (a * b));
    }

    //method with return type and with parameters

    int subtractNumbers(int a, int b) {
        return a - b;
    }

    public static void main(String[] args) {

        methodsEx obj = new methodsEx();
        obj.displayMessage();
        int c = obj.addNumbers();
        System.out.println(c);
        obj.multiplyNumbers(5, 10);
        int d=obj.subtractNumbers(7, 3);
        System.out.println(d);


    }
}
