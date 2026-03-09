package classesAndObjects;
record Bike(String model, int speed){}
public class recodsjava {
    public static void main(String [] argc)
    {
        Bike bike= new Bike("BMW", 200);
        System.out.println("brand "+ bike.model());
        System.out.println("speed "+ bike.speed());

    }

}
