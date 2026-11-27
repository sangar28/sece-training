package org.example;

import java.sql.SQLOutput;
import java.util.Scanner;

/**
 * Hello world!
 *
 */
public class App 
{
    public static void main( String[] args )
    {
        Rider rider = new Rider("sangar", 200);
        do{
        System.out.println("Welcome to CabBooking!");
        System.out.println("1.Book a Ride.");
        System.out.println("2.Add money to wallet.");
        System.out.println("3.Check Balance.");
        System.out.println("4.Exit()");

        System.out.println("Enter your choice: ");

        Scanner sc = new Scanner(System.in);
        int choice = sc.nextInt();


            switch (choice) {
                case 1:
                    handleBookRide(rider, sc);
                    break;
                case 2:
                    handleAddMoneyToWallet(rider, sc);
                    break;

                case 3:
                    handleCheckBalance(rider);
                    break;

                case 4:
                    System.out.println("Thankyou!");
                    sc.close();
                    return;
                default:
                    System.out.println("Please Enter the correct option...");

            }
        }while (true);


    }

    private static void handleCheckBalance(Rider rider) {
        System.out.println("your walletBalance is : " +  rider.getWalletBalance());




    }

    private static void handleAddMoneyToWallet(Rider rider , Scanner sc) {

        System.out.println("Enter amount you want to add : ");
        int amount = sc.nextInt();

        if(amount > 0)
        {
            int newBalance = amount + rider.getWalletBalance();
            rider.setWalletBalance(newBalance);
        }

        System.out.println("Amount " + amount + " successfully added to the wallet");

    }

    private static void handleBookRide(Rider rider, Scanner sc) {

        System.out.println("Enter the pickup Location: ");
        String pickup = sc.nextLine();
        System.out.println("Enter the drop Location: ");
        String drop = sc.nextLine();
        System.out.println("Enter the distance in Km: ");
        int distance = sc.nextInt();

        System.out.println("in which vehicle would you like to travel...");
        System.out.println("1. Bike.");
        System.out.println("2. Car.");
        System.out.println("3. Scooter");
        System.out.println("Enter your choice: ");

        int VehicleChoice = sc.nextInt();

        Ride ride = null;

        switch (VehicleChoice)
        {
            case 1:
                ride =  new Bike(pickup, drop, distance);
               break;
            case 2:
                ride = new Car(pickup, drop, distance);
                break;
            case 3:
                 ride = new Scooter(pickup, drop, distance);
                break;
            default:
                System.out.println("Invalid option! please enter correct option...");
        }


    }
}
