package model;

public class Card {
    private int cardNum;
    private int pin;
    private int balance;

    public Card(int pin, int balance, int cardNum) {
        this.pin = pin;
        this.balance = balance;
        this.cardNum = cardNum;
    }

    public boolean checkPin(int pin){
        return this.pin == pin;
    }

    public int getBalance() {
        return balance;
    }

}
