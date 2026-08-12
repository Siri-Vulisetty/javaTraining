package methods;

public class userdefined {


    public static void main(String[] args) {
        int a = 10;
        int b = 20;
        userdefined u=new userdefined();
        int sum = u.add(a, b);
        System.out.println("The sum of " + a + " and " + b + " is: " + sum);
    }

    public int add(int x, int y) {
        return x + y;
    }
}
