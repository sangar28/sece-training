package org.example;

public class Bike extends Ride{


    public Bike(String pickup, String drop, int distance){
        super(pickup,drop,distance);

    }

    @Override
    public int calculateFare() {
        return distance * 10;
    }
}
