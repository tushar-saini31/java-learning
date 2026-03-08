public class methodsJava {
    public static void main(String [] argc)
    {
        sayHello("Tushar");
        sayHello("rahul");
        sayHello("kunal");
        System.out.println(add(2,3));
    }

    private static void sayHello(String name) {
        System.out.println("MyName is "+name );
        System.out.println("aim doing well what are you doing");

    }
    private static int add(int a, int b) {
        return a + b;
    }

}
