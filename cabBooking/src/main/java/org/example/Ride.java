package org.example;

abstract public class Ride {

    protected String pickup;
    protected String drop;
    protected int distance;

    public Ride(String pickup, String drop, int distance) {
        this.pickup = pickup;
        this.drop = drop;
        this.distance = distance;
    }

    public abstract int calculateFare();
}
