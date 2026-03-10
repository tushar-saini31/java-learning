package Inheritence;

public class car extends Vehicle{
    private int doors;

    car(String brand, int speed, int doors){
        this.doors=doors;
        super(brand, speed);
    }
}
