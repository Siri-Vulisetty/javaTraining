public class variables {

    int a=10;//instance variable

    static int b=20;//static variable

    void display() {
        int c=30;//local variable
        System.out.println("Local variable c: "+c);
    }

    public static void main(String[] args) {
        variables obj=new variables();
        System.out.println("Instance variable a: "+obj.a);
        System.out.println("Static variable b: "+b);
        //System.out.println("Local variable c: "+c);
        obj.display();
    }

}
