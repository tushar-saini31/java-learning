public class operatorsjava {
    public static void main(String[] argc) {
        System.out.println((2 + 3) * 4);
        System.out.println("arthmetic opertaions");
        System.out.println("addition: " + (2 + 4));
        System.out.println("addition: " + (2 - 3));
        System.out.println("addition: " + (2 * 3));
        System.out.println("addition: " + (2 / 4));
        System.out.println("addition: " + (2 % 4));
        uninaryOperator();
        assigmentOperator();
    }

    public static void uninaryOperator() {
        System.out.println("uninary Operator");
        int a = 10;
        System.out.println("x++ " + (a++));
        System.out.println("++x " + (++a));
        System.out.println("x-- " + (a--));
        System.out.println("--x " + (--a));

    }
    public static void  assigmentOperator()
    {
       System.out.println("asssigmnent operator:");
       int y=10;
       y+=5;
       System.out.println("y after +=y"+y);
    }
}