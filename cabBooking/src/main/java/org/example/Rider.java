package org.example;

public class Rider {

    private String name;
    private int walletBalance;

    public Rider(String name, int walletBalance){
        this.name = name;
        this.walletBalance = walletBalance;
    }

    public String getName() {
        return name;
    }


    public int getWalletBalance() {
        return walletBalance;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setWalletBalance(int walletBalance) {
        this.walletBalance = walletBalance;
    }
}
