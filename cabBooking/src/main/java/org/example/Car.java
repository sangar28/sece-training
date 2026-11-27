package org.example;

public class Car extends Ride{

    public Car(String pickup, String drop, int distance){
        super(pickup, drop, distance);
    }
    @Override
    public int calculateFare() {
        return 20 * distance;
    }
}
