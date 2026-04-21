package service;

import enums.ATMOptionStateEnum;
import enums.ATMStateEnum;
import factory.ATMOptionStateFactory;
import factory.ATMStateFactory;
import model.Card;
import state.ATMState;

public class ATMService {
    private int atmBalance;
    private int TwoKNoteCount;
    private int FiveHunNoteCount;
    private int OneHunNoteCount;
    private ATMState currentState;
    private Card currentCard;

    public ATMService(Card currentCard, int oneHunNoteCount, int fiveHunNoteCount, int twoKNoteCount) {
        this.currentCard = currentCard;
        OneHunNoteCount = oneHunNoteCount;
        FiveHunNoteCount = fiveHunNoteCount;
        TwoKNoteCount = twoKNoteCount;

        this.atmBalance += oneHunNoteCount*100;
        this.atmBalance += fiveHunNoteCount*500;
        this.atmBalance += twoKNoteCount*2000;
    }

    public void setAtmState(ATMState state){
        this.currentState = state;
    }

    public void setCurrentCard(Card currentCard) {
        this.currentCard = currentCard;
    }
    public boolean checkPin(int pin){
        boolean isCorrectPin = false;
        try{
            isCorrectPin =  currentCard.checkPin(pin);
        }catch (Exception e){
            System.out.println("exception while checking pin: " + e.getMessage());
            return false;
        }
        return isCorrectPin;
    }

    public boolean cardHasAmount(int amount){
        return currentCard.getBalance()>=amount;
    }
    public int getCardBalance(){
        return currentCard.getBalance();
    }
    public void insertCard(Card card) {
        currentState.insertCard(card);
    }

    
    public void enterPin(int pin) {
        currentState.enterPin(pin);
    }

    
    public void chooseOption(ATMOptionStateEnum option) {
        currentState.chooseOption(option);
    }

    
    public void dispenseCash(int amount) {
        currentState.dispenseCash(amount);
    }
    

    public int getTwoKNoteCount() {
        return TwoKNoteCount;
    }

    public int getFiveHunNoteCount() {
        return FiveHunNoteCount;
    }

    public int getOneHunNoteCount() {
        return OneHunNoteCount;
    }

    public void setFiveHunNoteCount(int fiveHunNoteCount) {
        FiveHunNoteCount = fiveHunNoteCount;
    }

    public void setTwoKNoteCount(int twoKNoteCount) {
        TwoKNoteCount = twoKNoteCount;
    }

    public void setOneHunNoteCount(int oneHunNoteCount) {
        OneHunNoteCount = oneHunNoteCount;
    }

    public int getAtmBalance() {
        return atmBalance;
    }

    public void setAtmBalance(int atmBalance) {
        this.atmBalance = atmBalance;
    }

    public void printAvailableNotes(){
        System.out.println("ATM Balance : " + atmBalance);
        System.out.println("2000 -> " + TwoKNoteCount);
        System.out.println("500  -> " + FiveHunNoteCount);
        System.out.println("100  -> " + OneHunNoteCount);
    }
}
