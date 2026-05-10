package Bike;

public class Bike {
    private boolean powerOn = true;
    private int gear;
    int setSpeed;

    private int decrements;

    public boolean isOn() {
        return powerOn;

    }

    public void turnOn() {
        System.out.println("Bike is on");
    }

    public void turnOff() {
        System.out.println("Bike is off");

    }


    public int accelerate(int speed) {
        return speed + 1;
    }

    public int increaseByGearTwo(int speed) {
        return speed + 2;
    }

    public int increaseByGearThree() {
        return gear + 38;
    }

    public int increaseByGearFour() {
        return gear + 48;
    }

    public int decelerate(int speed) {
        return speed - 1;

    }

    public int getGearOne(int speed) {
         if(speed <= 0 || speed >= 20)  {
             System.out.println("Gear One");
         }return speed;
     }

}
