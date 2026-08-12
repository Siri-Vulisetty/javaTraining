package methods;

public class constructorEx {

    constructorEx(){

        System.out.println("Default Constructor");
    }
    constructorEx(int a){

        System.out.println("a value is: "+a);
    }

    public static void main(String[] args) {

        constructorEx obj = new constructorEx();
        constructorEx obj2 = new constructorEx(10);
        constructorEx obj3 = new constructorEx(20);


    }

}
