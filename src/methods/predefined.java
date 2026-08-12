package methods;

public class predefined {

    public static void main(String[] args) {

        String str = "Hello, World!";
        int length = str.length();
        System.out.println("Length of the string: " + length);

        String upperCaseStr = str.toUpperCase();
        System.out.println("Uppercase string: " + upperCaseStr);

        String lowerCaseStr = str.toLowerCase();
        System.out.println("Lowercase string: " + lowerCaseStr);

        String replacedStr = str.replace("World", "Java");
        System.out.println("Replaced string: " + replacedStr);

        boolean containsHello = str.contains("Hello");
        System.out.println("Contains 'Hello': " + containsHello);

        System.out.println(Math.max(8, 12)); // Output: 12
    }
}
