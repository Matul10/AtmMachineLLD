package state;

import enums.ATMOptionStateEnum;
import enums.ATMStateEnum;
import factory.ATMStateFactory;
import model.Card;
import service.ATMService;

public class CardInsertedState implements  ATMState{
    private ATMService atmMachine;

    public CardInsertedState(ATMService atmMachine) {
        this.atmMachine = atmMachine;
    }

    @Override
    public void insertCard(Card card) {

    }

    @Override
    public void enterPin(int pin) {
        boolean isCorrectPin = atmMachine.checkPin(pin);
        if(!isCorrectPin){
            System.out.println("Incorrect PIN");
            ejectCard();
        }
        else{
            System.out.println("PIN is correct!! ");
            atmMachine.setAtmState(ATMStateFactory.get(ATMStateEnum.AUTHENTICATED,atmMachine));
        }
    }

    @Override
    public void chooseOption(ATMOptionStateEnum option) {

    }

    @Override
    public void dispenseCash(int amount) {

    }

    @Override
    public void ejectCard() {
        atmMachine.setCurrentCard(null);
        atmMachine.setAtmState(ATMStateFactory.get(ATMStateEnum.IDLE,atmMachine));
        System.out.println("card ejected in card inserted state!! ");

    }
}
