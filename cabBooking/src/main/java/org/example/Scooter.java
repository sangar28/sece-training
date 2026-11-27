package org.example;

public class Scooter extends Ride
{

    public Scooter(String pickup, String drop, int distance) {
        super(pickup, drop, distance);
    }

    @Override
    public int calculateFare() {
        return 8 * distance;
    }
}
