package encapsulation;

class Car {
    private String brand;
     private String color;
    private int speed;

    public Car(String brand, String color, int speed)
    {
        System.out.println("constructor is called");
        this.brand=brand;
        this.color=color;
        setterspeed(speed);
    }

    public void drive()
    {
        System.out.println("driving the car");
        System.out.println(brand);
        System.out.println(color);
        System.out.println(speed);
    }
    public void setterspeed(int speed)
    {
        if(speed<0)
            speed=0;
        this.speed=speed;
    }
    public int getterspeed()
    {
        return speed;
    }
}

public class encapsulationDemo {
    public static void main(String [] argc)
    {
        Car c1= new Car("Mahindra", "red", 120);
        c1.setterspeed((20));
        c1.drive();
        Car c2= new Car("Toyota","White", -100 );
        c2.drive();

    }
}
