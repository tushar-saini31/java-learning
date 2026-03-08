package classesAndObjects;

public class car {
    String brand;
    String color;
    private int speed;

    public car(String brand, String color, int speed)
    {
        System.out.println("constructor is called");
        this.brand=brand;
        this.color=color;
        this.speed=speed;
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
        this.speed=speed;
    }
    public int getterspeed()
    {
        if(speed<0)
            return 0;
//        System.out.println("The speed is :"+speed);
        return speed;
    }


}
