package classesAndObjects;

public class classesObjectDema {
    public static void main(String[] argc)
    {
        car car1= new car("mahindra", "red",100);
//       car1.speed=100;
//        car1.brand="mahindra";
//        car1.color="red";
        car1.setterspeed(-200);
        car1.drive();
        System.out.println(car1.getterspeed());

        car car2= new car("suzuki", "green", 100);
//        car2.speed=120;
//        car2.brand="toyota";
//        car2.color="White";

        car2.drive();

    }

}
