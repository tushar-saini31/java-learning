package Inheritence;

public class Vehicle {
    private String brand;
    private  int speed;

    Vehicle( String brand, int speed){
        this.brand=brand;
        this.speed=speed;
    }

    public  int getspeed()
    {
         return speed;
    }
    public void setspeed(int speed)
    {
        this.speed=speed;
    }
    public void display()
    {
        System.out.println("Brand :" + brand +" speed : "+ speed);
    }

}
