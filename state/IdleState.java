package state;

import enums.ATMOptionStateEnum;
import enums.ATMStateEnum;
import factory.ATMStateFactory;
import model.Card;
import service.ATMService;

public class IdleState implements ATMState{
    private ATMService atmMachine;

    public IdleState(ATMService atmMachine) {
        this.atmMachine = atmMachine;
    }

    @Override
    public void insertCard(Card card) {
        atmMachine.setCurrentCard(card);
        atmMachine.setAtmState(ATMStateFactory.get(ATMStateEnum.CARDINSERTED,atmMachine));
    }

    @Override
    public void enterPin(int pin) {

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
        System.out.println("card ejected in idle state!! ");
    }
}
