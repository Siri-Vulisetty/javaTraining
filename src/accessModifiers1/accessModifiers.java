package accessModifiers1;

public class accessModifiers {

    private int a=10; // This will cause a compilation error because 'private' cannot be used in a local variable declaration

    int b=20; // default access modifier

    protected int c=30; // default access modifier

    public int d=40; // public access modifier

    public static void main(String[] args) {

        // Access Modifiers in Java
        // 1. Public: The class, method, or variable is accessible from any other class.
        // 2. Private: The class, method, or variable is accessible only within the same class.
        // 3. Protected: The class, method, or variable is accessible within the same package and subclasses.
        // 4. Default (no modifier): The class, method, or variable is accessible only within the same package.

        System.out.println("Access Modifiers in Java");

        accessModifiers a = new accessModifiers();

        System.out.println("Private variable a: " + a.a);
        System.out.println("Default variable b: " + a.b);
        System.out.println("Protected variable c: " + a.c);
        System.out.println("Public variable d: " + a.d);




    }
}
